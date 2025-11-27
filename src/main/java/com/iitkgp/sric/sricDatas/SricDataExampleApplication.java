/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.iitkgp.sric.sricDatas;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

/**
 *
 * @author DELL
 */
@SpringBootApplication//(exclude = ErrorMvcAutoConfiguration.class)
@EnableJpaRepositories("com.iitkgp.sric.*")
 @EntityScan(basePackages = { "com.iitkgp.sric.*" })
//@EnableJpaRepositories(basePackages = {"com.iitkgp.sric"})
//public class SricDataExampleApplication {
public class SricDataExampleApplication extends SpringBootServletInitializer {
    
    public static void main(String[] args) {
        SpringApplication.run(SricDataExampleApplication.class, args);
    }

    @Override
    protected SpringApplicationBuilder configure(SpringApplicationBuilder application) {
        return application.sources(SricDataExampleApplication.class);
    }
}
