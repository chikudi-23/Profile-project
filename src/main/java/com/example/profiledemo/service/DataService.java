
package com.example.profiledemo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DataService {

    @Autowired
    private String dataSource;

    public void connect() {
        System.out.println("-- "+ dataSource);
    }
}
