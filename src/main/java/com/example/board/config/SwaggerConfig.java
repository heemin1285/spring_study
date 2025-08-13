package com.example.board.config;

import org.springframework.beans.factory.annotation.Configurable;
import org.springframework.context.annotation.Bean;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;




@Configurable 
public class SwaggerConfig {


	
	@Bean
	
	OpenAPI openAPI() {
		
		return new OpenAPI().components(new Components()).info(apiInfo());
				
		
	}
	
	private Info apiInfo() {
		
		return new Info()
					.title("연습용 API 문서")
					.description("이거는 스웨거로 api문서를 만들어보는걸 연습해보는거입니다.")
					.version("0.0.1");
		
		
		
	}
	
	
	
	
}
