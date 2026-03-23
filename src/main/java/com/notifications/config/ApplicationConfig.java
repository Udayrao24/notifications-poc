package com.notifications.config;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@Slf4j
public class ApplicationConfig {

    @Bean
    CommandLineRunner startupLogger() {
        return args -> log.info("Notification POC application is ready");
    }
}

