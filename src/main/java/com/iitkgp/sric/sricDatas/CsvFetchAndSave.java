/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.iitkgp.sric.sricDatas;

import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvException;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author DELL
 */
@RestController
public class CsvFetchAndSave {
    public static void main(String[] args) {
        String csvFilePath = "D:\\RYTWIKA\\dumpdata\\sample_project_master.csv"; // Replace with your CSV file path

        try (CSVReader reader = new CSVReader(new FileReader(csvFilePath))) {
            List<String[]> allRows = reader.readAll(); // Reads all data into a List of String arrays

            // Iterate and process the data
            for (String[] row : allRows) {
                for (String cell : row) {
                    System.out.print(cell + "\t");
                }
            }
                System.out.println("List Size:  "+allRows.size());
        } catch (IOException | CsvException e) {
            e.printStackTrace();
        }
    }

    
}
