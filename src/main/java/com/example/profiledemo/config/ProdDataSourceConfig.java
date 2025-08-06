
package com.example.profiledemo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration
@Profile("prod")
public class ProdDataSourceConfig {

    @Bean
    public String dataSource() {
        System.out.println("--- Loaded Prod DataSource");
        return "Connected to MySQL Prod Database";
    }
}
