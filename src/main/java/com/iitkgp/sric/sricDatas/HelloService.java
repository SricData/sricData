/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.iitkgp.sric.sricDatas;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.opencsv.CSVReader;
import com.opencsv.bean.CsvToBean;
import com.opencsv.bean.CsvToBeanBuilder;
import com.opencsv.exceptions.CsvException;
import io.micrometer.common.util.StringUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import org.apache.commons.io.FilenameUtils;
import org.json.CDL;
import org.json.JSONArray;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartRequest;

/**
 *
 * @author DELL
 */
@Service
public class HelloService {
    
    @Autowired
    HelloDao helloDao;

    public String getCsv(HttpServletRequest request, HttpSession session) {
        String csvFilePath = "D:\\RYTWIKA\\dumpdata\\sample_project_master.csv";
        String outString="";
        try (CSVReader reader = new CSVReader(new FileReader(csvFilePath))) {
            List<String[]> allRows = reader.readAll(); 
            List pmList= new ArrayList();
            JSONArray jsonArray = new JSONArray(allRows);
            for (String[] row : allRows) {
            int count=0;            
            ProjectMaster pm=new ProjectMaster();
                for (String cell : row) {
                    if(count==0){
                    }
                    if(count==0){
                        String projectId=cell;
                        System.out.println("projectId ==> "+projectId);
                        pm.setProjectId(projectId);
                    }
                    if(count==1){
                        String projectName=cell;
                        System.out.println("project name ==> "+projectName);
                        pm.setProjectName(projectName);
                    }
                    count++;
                }
                pmList.add(pm);
            }
            helloDao.saveAll(pmList);
            outString=jsonArray.toString();
        } catch (IOException | CsvException e) {
            e.getMessage();
        }
        return outString;
    }
    public String saveCsv(HttpServletRequest request, HttpSession session) {
        String csvFilePath = "D:\\RYTWIKA\\dumpdata\\sample_project_master.csv";// Replace with your CSV file path
        String outString="";
        try (CSVReader reader = new CSVReader(new FileReader(csvFilePath))) {
            CsvToBean<ProjectMaster> csvToBean = new CsvToBeanBuilder<ProjectMaster>(reader)
                        .withType(ProjectMaster.class)
                        .withIgnoreLeadingWhiteSpace(true)
                        .build();

                List<ProjectMaster> entities = csvToBean.parse();
                System.out.println("====>"+entities.toString());
                helloDao.saveAll(entities);
        } catch ( Exception e) {
            e.getMessage();
        }
        return outString;
    }
    public String getCsvToJSON(HttpServletRequest request, HttpSession session) throws FileNotFoundException, JsonProcessingException {
        String csvFilePath = "D:\\RYTWIKA\\dumpdata\\sample_project_master.csv";// Replace with your CSV file path
        InputStream inputStream = new FileInputStream(csvFilePath);
        String csvAsString = new BufferedReader(new InputStreamReader(inputStream)).lines().collect(Collectors.joining("\n"));
        String json = CDL.toJSONArray(csvAsString).toString();
        ObjectMapper objectMapper= new ObjectMapper();
        
//        Map<String,List<ProjectMaster>> data=objectMapper.readValue(json, new com.fasterxml.jackson.core.type.TypeReference<Map<String,List<ProjectMaster>>>(){});
        List<ProjectMaster> pmList=objectMapper.readValue(json, new com.fasterxml.jackson.core.type.TypeReference<List<ProjectMaster>>(){});
//        List<ProjectMaster> pmList = objectMapper.readValue(json, new TypeReference<List<ProjectMaster>>());
        
        helloDao.saveAll(pmList);
        return json;        
    }

    Map sampleJsonUpload(HttpServletRequest request,MultipartRequest multipartRequest) throws JsonProcessingException, IOException {
        System.out.println("============ enters sampleJsonUpload ==============");
        MultipartFile file = multipartRequest.getFile("upload_file");
        String message="";
        String css="";
        if (!file.isEmpty()) {
            String file_extension = FilenameUtils.getExtension(file.getOriginalFilename());
            System.out.println("File name ===========> "+file.getOriginalFilename());
            String fileName=file.getOriginalFilename();
            if (file_extension.equalsIgnoreCase("csv") ) {
                InputStream inputStream=file.getInputStream();
                String csvAsString = new BufferedReader(new InputStreamReader(inputStream)).lines().collect(Collectors.joining("\n"));
                String json = CDL.toJSONArray(csvAsString).toString();
                ObjectMapper objectMapper= new ObjectMapper();
                if(! StringUtils.isBlank(fileName) && fileName.equalsIgnoreCase("project_master.csv")){
                    List<ProjectMaster> pmList=objectMapper.readValue(json, new com.fasterxml.jackson.core.type.TypeReference<List<ProjectMaster>>(){});
//                    List<ProjectMaster> pmList = objectMapper.readValue(json, new TypeReference<List<ProjectMaster>>(){});
                    helloDao.saveAll(pmList);
                    message="File Uploaded successfully.";
                }else{
                    message="Table Not Present For The CSV File: "+fileName;
                    css = "Error.";
                }
            } else {
                message = "Upload only CSV file";
                css = "Error.";
            }
        } else {
            message = "No file to upload";
            css = "Error.";
        }
        System.out.println("============ exits sampleJsonUpload ==============");
        Map<String, Object> valueMap = new HashMap();
        valueMap.put("message", message);
        valueMap.put("css", css);
        return valueMap;
    }
    
}
