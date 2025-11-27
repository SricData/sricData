/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.iitkgp.sric.sricDatas;

/**
 *
 * @author DELL
 */
import java.sql.*;

public class TestConnection {
    public static void main(String[] args) throws SQLException {
        Connection conn = DriverManager.getConnection(
            "jdbc:postgresql://localhost:5432/sricData", "postgres", "msRyt@2025");
        System.out.println("Connected!");
        conn.close();
    }
}
