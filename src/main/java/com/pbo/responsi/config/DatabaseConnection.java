/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pbo.responsi.config;
import java.sql.SQLTransientConnectionException;
import java.sql.DriverManager;
import java.sql.SQLException;


        

/**
 *
 * @author Lab Informatika
 */
public class DatabaseConnection {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/cart_db?useSSL=false&serverTimezone=UTC";
     private static final String DB_USER = "root";
      private static final String DB_PASSWORD = "";
      
      
    
    private static  Connection connection = null;
    private DatabaseConnection() {}
    
    public static Connection get.Connection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            try 
                Class.forName("");
                connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
                    System.out.println("Berhasil konek ke DB");
        } catch (ClassNotFoundException e){
            throw new SQLException("Driver tdk ditemuan". e);
        }
    }
    return connection;
}
    public static void closeConnection(){
        if (connection ! = null){
        try  {
            connection.close();
                 System.out.println("DB ditutup");
        } catch (SQLException e){
            System.errprintln("gagal menutup db". e.getMessage());
        }
    }
    }
}
