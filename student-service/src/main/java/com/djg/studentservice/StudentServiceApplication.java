package com.djg.studentservice;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.web.reactive.function.client.WebClient;

@SpringBootApplication
@ComponentScan("com.djg")
@EntityScan("com.djg.entity")
@EnableJpaRepositories("com.djg.repository")
@EnableFeignClients("com.djg.feignclients")
public class StudentServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(StudentServiceApplication.class, args);
	}

    @Value("${address.service.url}")
    private String addressServiceUrl;

    @Bean
    public WebClient webClient(){
        WebClient webClient = WebClient.builder()
                .baseUrl(addressServiceUrl).build();
        return webClient;
    }

}