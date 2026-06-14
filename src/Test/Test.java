/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Test;

import java.sql.*;
import config.DatabaseConfig;

/**
 *
 * @author Lenovo
 */
public class Test {

    public static void main(String[] args) {
        Connection conn = DatabaseConfig.getConnection();

        if (conn != null) {
            System.out.println("Database connection successful!");
        } else {
            System.out.println("Database connection failed!");
        }
    }

}
