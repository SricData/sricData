/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.iitkgp.sric.sricDatas;

import com.fasterxml.jackson.core.JsonProcessingException;
import jakarta.servlet.http.HttpServletRequest;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartRequest;

/**
 *
 * @author DELL
 */
@Controller
public class ViewController {
    
    @Autowired
    HelloService helloService;
    
    @GetMapping("/hello")
    public String showHomePage(Model model){
        model.addAttribute("message","hello rytwika");
        return "index";
    }
    @GetMapping("/greet")
    public String greet() {
            return "greet";
    }
    @GetMapping("/sricDataUpload")
    public String sricDataUpload(Model model){
        model.addAttribute("message","hello rytwika");
        return "SricDataUpload";
    
    }
    @ResponseBody
        @RequestMapping(value = "/SampleCsvUpload",method = {RequestMethod.POST})
    
    public Map getCsvToJSON(HttpServletRequest  request,MultipartRequest multipartRequest) 
            throws FileNotFoundException, JsonProcessingException, IOException {
        System.out.println(" =========== in controller ==============");
        return helloService.sampleJsonUpload(request,multipartRequest);
    }
    
//    static class Greeting {
//            private String value;
//
//            public String getValue() {
//                    return value;
//            }
//
//            public void setValue(String value) {
//                    this.value = value;
//            }
//    }
//    
}
