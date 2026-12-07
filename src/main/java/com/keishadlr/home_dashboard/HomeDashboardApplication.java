package com.keishadlr.home_dashboard;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestClient;

@SpringBootApplication
public class HomeDashboardApplication {

	public static void main(String[] args) {
		SpringApplication.run(HomeDashboardApplication.class, args);
	}

    @Bean
    public RestClient restClient() {
        return RestClient.create();
    }
}
