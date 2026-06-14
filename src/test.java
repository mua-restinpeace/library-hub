/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import config.DatabaseConfig;
import java.sql.Connection;
import org.mindrot.jbcrypt.BCrypt;

/**
 *
 * @author Lenovo
 */
public class test {

    public static void main(String[] args) {
        Connection conn = DatabaseConfig.getConnection();
        if (conn != null) {
            System.out.println("Success");
            String hashed = BCrypt.hashpw("password", BCrypt.gensalt());
            System.out.println(hashed); // copy this output
            DatabaseConfig.closeConnection();
        } else {
            System.out.println("Failed");
        }
    }
}
