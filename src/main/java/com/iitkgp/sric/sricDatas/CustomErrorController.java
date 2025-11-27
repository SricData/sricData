/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.iitkgp.sric.sricDatas;

import org.springframework.boot.web.servlet.error.ErrorController;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 *
 * @author DELL
 */
@ControllerAdvice
public class CustomErrorController implements ErrorController{
    @RequestMapping("/error")
    public String handleError() {
        // Return your custom error page
        return "error/customError"; // maps to src/main/resources/templates/error/customError.html (Thymeleaf example)
    }
    
}
