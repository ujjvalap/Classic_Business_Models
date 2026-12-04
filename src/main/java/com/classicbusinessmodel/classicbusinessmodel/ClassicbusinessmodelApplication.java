package com.classicbusinessmodel.classicbusinessmodel;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.web.config.EnableSpringDataWebSupport;
import org.springframework.data.web.config.EnableSpringDataWebSupport.PageSerializationMode;

@SpringBootApplication
@EnableSpringDataWebSupport(
		pageSerializationMode = PageSerializationMode.VIA_DTO
)
public class ClassicbusinessmodelApplication {

	public static void main(String[] args) {
		SpringApplication.run(
				ClassicbusinessmodelApplication.class, args);
	}
}