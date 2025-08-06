
package com.example.profiledemo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration
@Profile("dev")
public class DevDataSourceConfig {

    @Bean
    public String dataSource() {
        System.out.println("--- Loaded Dev DataSource");
        return "Connected to H2 Dev Database";
    }
}
