package com.example.miniprojectss13;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

import com.example.miniprojectss13.security.JwtProperties;

@EnableConfigurationProperties(JwtProperties.class)
@EnableJpaAuditing
@SpringBootApplication
public class Miniprojectss13Application {

    public static void main(String[] args) {
        SpringApplication.run(Miniprojectss13Application.class, args);
    }

}
