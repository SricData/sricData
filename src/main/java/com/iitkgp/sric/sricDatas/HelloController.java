/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.iitkgp.sric.sricDatas;

import com.fasterxml.jackson.core.JsonProcessingException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import java.io.FileNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author DELL
 */
@RestController
public class HelloController {
    
    @Autowired
    HelloService helloService;
    
    @GetMapping("/")
    public String home() {
            return "Greetings from Spring Boot!";
    }
    @GetMapping("/getCSV")
    public String getCsv(HttpServletRequest  request,HttpSession session) {
        return helloService.getCsv(request, session);
    }
    @GetMapping("/saveCSV")
    public String saveCsv(HttpServletRequest  request,HttpSession session) {
        return "Hello Rytwika";
//        return helloService.saveCsv(request, session);
    }
    @GetMapping("/getCsvToJSON")
    public String getCsvToJSON(HttpServletRequest  request,HttpSession session) throws FileNotFoundException, JsonProcessingException {

        return helloService.getCsvToJSON(request, session);
    }
//    
}
