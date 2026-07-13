package com.it.asset;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@MapperScan("com.it.asset.infra.persistence")
@SpringBootApplication
public class AssetDemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(AssetDemoApplication.class, args);
	}

}
