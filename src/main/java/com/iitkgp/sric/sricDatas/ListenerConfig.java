/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.iitkgp.sric.sricDatas;

/**
 *
 * @author DELL
 */
import org.springframework.boot.web.servlet.ServletListenerRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ListenerConfig {

    @Bean
    public ServletListenerRegistrationBean<DriverCleanupListener> driverCleanupListener() {
        ServletListenerRegistrationBean<DriverCleanupListener> listenerRegBean =
                new ServletListenerRegistrationBean<>();
        listenerRegBean.setListener(new DriverCleanupListener());
        return listenerRegBean;
    }
}

