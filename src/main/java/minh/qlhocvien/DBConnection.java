/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package minh.qlhocvien;
import java.sql.*;
/**
 *
 * @author MSI
 */
public class DBConnection {
    public static Connection getConnection(){
        Connection con = null;
        String user = "sa";
        String pass = "123";
        String url = "jdbc:sqlserver://localhost:1433;databaseName=QLHOCVIEN;encrypt=true;trustServerCertificate=true";
        try{
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            con = DriverManager.getConnection(url, user, pass);
        } catch (ClassNotFoundException | SQLException e){
            e.printStackTrace();
        }
        return con;
    } 
    public static void main(String[] args){
        if(getConnection() != null){
            System.out.println("Success");
        }
    }
}
