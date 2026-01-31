/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package db;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
//singleton design pattern
public class Dbconnection {
    private static Dbconnection dbcon;
    private Connection conn;
    
    private Dbconnection() throws ClassNotFoundException, SQLException{
   
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection("jdbc:mysql://localhost:3309/posdb","root","1234");
    }
    
    public Connection getConn(){
        return conn;
    }
    
    public static Dbconnection getInstance() throws ClassNotFoundException, SQLException{
        
        if(dbcon == null){
        dbcon = new Dbconnection();
        }
        
        return dbcon;
        
    }
    
}
