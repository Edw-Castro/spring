package com.spring.mvc.curso.udemy.spring_web_mvc;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
// import org.springframework.context.annotation.PropertySource;
// import org.springframework.context.annotation.PropertySources;

// PropertySource es para añadir achivos propios de configuración
// distions al application.properties
// @PropertySource("classpath:values.properties")
// @PropertySources({
// 	@PropertySource("classpath:values.properties"),
// })
@SpringBootApplication
public class SpringWebMvcApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringWebMvcApplication.class, args);
	}

}
