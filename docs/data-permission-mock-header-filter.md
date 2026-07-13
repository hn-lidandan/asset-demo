# DataPermission 本地 Mock 用户 Header 方案

## 背景

当前项目引入了 `data-permission-spring-boot-starter`，并在 `application.yaml` 中开启了 Web 拦截：

```yaml
data-permission:
  enabled: true
  web:
    enabled: true
```

请求进入业务接口前，会先经过 `DataPermissionWebInterceptor`。拦截器内部会执行：

```java
PermissionIdentity identity = this.identityExtractor.extract(request);
```

默认的 `identityExtractor` 是 `HeaderPermissionIdentityExtractor`，它会从请求 Header 中读取用户身份信息。如果本地调试时没有网关、登录态或上游系统传递这些 Header，请求会因为缺少身份信息被拦截。

本方案通过 Servlet Filter 在进入 `DataPermissionWebInterceptor` 前，为请求补齐 mock 用户 Header。

## 执行链路

请求链路如下：

```text
客户端请求
  -> MockPermissionHeaderFilter
      -> 包装 HttpServletRequest，补充用户身份 Header
  -> DataPermissionWebInterceptor
      -> identityExtractor.extract(request)
      -> 从 Header 中解析 PermissionIdentity
  -> Controller / Service
```

Servlet Filter 会早于 Spring MVC 的 `HandlerInterceptor` 执行，所以可以在 `identityExtractor.extract(request)` 之前补齐 Header。

## 默认 Header

starter 默认读取以下 Header：

| Header | 说明 | 是否必需 |
| --- | --- | --- |
| `X-Tenant-Id` | 租户 ID | 是 |
| `X-User-Id` | 用户 ID | 是 |
| `X-Dept-Id` | 部门 ID | 是 |
| `X-Role-Id` | 角色 ID | 是 |
| `X-Trace-Id` | 链路追踪 ID | 否 |
| `X-Client-App` | 客户端应用名 | 否 |

其中 `X-Tenant-Id`、`X-User-Id`、`X-Dept-Id`、`X-Role-Id` 缺失时，默认 extractor 会抛出权限异常，最终返回 403。

## 实现代码

建议将 Filter 放到基础设施配置包，例如：

```text
src/main/java/com/it/asset/infra/config/MockPermissionHeaderFilter.java
```

示例代码：

```java
package com.it.asset.infra.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletRequestWrapper;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Collections;
import java.util.Enumeration;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.UUID;

@Component
@Profile("local")
public class MockPermissionHeaderFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException {
        Map<String, String> mockHeaders = new LinkedHashMap<>();
        mockHeaders.put("X-Tenant-Id", "tenant-001");
        mockHeaders.put("X-User-Id", "mock-user-001");
        mockHeaders.put("X-Dept-Id", "dept-001");
        mockHeaders.put("X-Role-Id", "role-admin");
        mockHeaders.put("X-Trace-Id", UUID.randomUUID().toString());
        mockHeaders.put("X-Client-App", "asset-demo");

        HttpServletRequest wrappedRequest =
                new MockHeaderRequestWrapper(request, mockHeaders);

        filterChain.doFilter(wrappedRequest, response);
    }

    private static class MockHeaderRequestWrapper extends HttpServletRequestWrapper {

        private final Map<String, String> mockHeaders;

        MockHeaderRequestWrapper(HttpServletRequest request, Map<String, String> mockHeaders) {
            super(request);
            this.mockHeaders = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
            this.mockHeaders.putAll(mockHeaders);
        }

        @Override
        public String getHeader(String name) {
            String original = super.getHeader(name);
            if (original != null && !original.isBlank()) {
                return original;
            }
            return mockHeaders.get(name);
        }

        @Override
        public Enumeration<String> getHeaders(String name) {
            String value = getHeader(name);
            if (value == null) {
                return Collections.emptyEnumeration();
            }
            return Collections.enumeration(List.of(value));
        }

        @Override
        public Enumeration<String> getHeaderNames() {
            Set<String> names = new LinkedHashSet<>();
            Enumeration<String> originalNames = super.getHeaderNames();
            while (originalNames.hasMoreElements()) {
                names.add(originalNames.nextElement());
            }
            names.addAll(mockHeaders.keySet());
            return Collections.enumeration(names);
        }
    }
}
```

## 启用方式

该 Filter 使用了 `@Profile("local")`，只在 `local` 环境生效。

启动时可以指定：

```bash
./mvnw spring-boot:run -Dspring-boot.run.profiles=local
```

或在本地配置中开启：

```yaml
spring:
  profiles:
    active: local
```

不要在生产环境启用该 Profile。

## 本地 Mock PermissionContext

Filter 只负责补齐 Header，让默认的 `HeaderPermissionIdentityExtractor` 可以解析出 `PermissionIdentity`。拦截器后续还会执行：

```java
PermissionContext context = contextManager.getContext(identity);
PermissionContextHolder.set(context);
```

如果本地没有启动权限中心，可以再提供一个 `local` profile 下的 `PermissionContextManager` mock。你的本地权限中心存在时，不需要添加下面这个 mock。

可选示例代码如下：

```java
package com.it.asset.infra.config;

import org.com.it.permission.context.PermissionContextManager;
import org.com.it.permission.identity.PermissionIdentity;
import org.com.it.permission.model.PermissionContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import java.time.LocalDateTime;
import java.util.List;

@Configuration
@Profile("local")
public class MockPermissionContextManagerConfig {

    @Bean
    public PermissionContextManager permissionContextManager() {
        return new PermissionContextManager() {

            @Override
            public PermissionContext getContext(PermissionIdentity identity) {
                PermissionContext context = new PermissionContext();
                context.setTenantId(identity.getTenantId());
                context.setUserId(identity.getUserId());
                context.setDeptScope(List.of(identity.getDeptId()));
                context.setDataLevelScope(List.of("ALL"));
                context.setDenyAll(false);
                context.setVersion(1L);
                context.setExpiresAt(LocalDateTime.now().plusHours(1));
                return context;
            }

            @Override
            public String buildCacheKey(PermissionIdentity identity) {
                return String.join(":",
                        identity.getClientApp(),
                        identity.getTenantId(),
                        identity.getUserId(),
                        identity.getDeptId(),
                        identity.getRoleId());
            }

            @Override
            public void evict(PermissionIdentity identity) {
                // Local mock does not cache permission context.
            }

            @Override
            public void clear() {
                // Local mock does not cache permission context.
            }
        };
    }
}
```

这样本地链路会变成：

```text
MockPermissionHeaderFilter
  -> 补齐身份 Header
DataPermissionWebInterceptor
  -> HeaderPermissionIdentityExtractor 解析 PermissionIdentity
  -> MockPermissionContextManager 返回 PermissionContext
  -> PermissionContextHolder.set(context)
业务代码
  -> PermissionContextHolder.require()
```

## 覆盖策略

示例实现采用“缺失才补齐”的策略：

```java
String original = super.getHeader(name);
if (original != null && !original.isBlank()) {
    return original;
}
return mockHeaders.get(name);
```

也就是说：

- 请求本身携带了真实 Header，则优先使用真实 Header。
- 请求没有携带 Header，则使用本地 mock 值。

这样便于本地联调时临时切换不同用户身份。

## 联调示例

如果不想依赖 Filter，也可以直接在请求中传 Header：

```bash
curl 'http://localhost:8082/asset-demo/xxx' \
  -H 'X-Tenant-Id: tenant-001' \
  -H 'X-User-Id: mock-user-001' \
  -H 'X-Dept-Id: dept-001' \
  -H 'X-Role-Id: role-admin'
```

请求显式传入的 Header 会优先于 Filter 的默认 mock 值。

## 注意事项

该方案只负责 mock `PermissionIdentity`，也就是解决：

```java
this.identityExtractor.extract(request)
```

这一阶段的用户身份解析问题。

后续 `DataPermissionWebInterceptor` 还会执行：

```java
PermissionContext context = contextManager.getContext(identity);
```

默认实现会根据 `PermissionIdentity` 请求权限中心：

```yaml
spring:
  data-permission:
    service-url: http://localhost:8081/data-auth-center/data-permissions/context
```

如果本地没有启动权限中心，仅添加 Header 仍可能在获取 `PermissionContext` 时失败。权限中心存在时，保留 Header Filter 即可，让 starter 继续调用真实权限中心。

## 适用场景

适合：

- 本地开发时没有网关或登录系统。
- 接口调试时希望默认带上一个固定用户。
- 保留 starter 默认 `HeaderPermissionIdentityExtractor` 行为。

不适合：

- 生产环境。
- 需要精确验证鉴权链路真实性的集成测试。
- 权限中心不可用且未 mock `PermissionContext` 的场景。
