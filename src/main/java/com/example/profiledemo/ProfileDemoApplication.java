
package com.example.profiledemo;

import com.example.profiledemo.service.DataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import jakarta.annotation.PostConstruct;


@SpringBootApplication
public class ProfileDemoApplication {

    @Autowired
    private DataService dataService;

    public static void main(String[] args) {
        SpringApplication.run(ProfileDemoApplication.class, args);
    }

    @PostConstruct
    public void init() {
        dataService.connect();
    }
}
