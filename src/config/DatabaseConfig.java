/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package config;
import java.sql.Connection;
import java.sql.DriverManager;

/**
 *
 * @author Lenovo
 */
public class DatabaseConfig {
    private static final String URL = "jdbc:mysql://localhost:3306/library_management";
    private static final String USER = "root";
    private static final String PASSWORD = "";
    
    private static Connection connection = null;
    
    private DatabaseConfig() {}
    
    public static Connection getConnection(){
        try {
            if(connection == null || connection.isClosed()){
                connection = DriverManager.getConnection(URL, USER, PASSWORD);
                System.out.println("Database connected.");
            }
        } catch (Exception e) {
            System.err.println("Connection failed: "+ e.getMessage());
            e.printStackTrace();
        }
        
        return connection;
    }
    
    public static void closeConnection(){
        try {
            if(connection != null || !connection.isClosed()){
                connection.close();
                connection = null;
                System.out.println("Connection close successfully.");
            }
        } catch (Exception e) {
            System.err.println("Failed to close connection:"+e.getMessage());
        }
    }
    
}
