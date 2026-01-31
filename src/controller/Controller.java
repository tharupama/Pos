/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;
import model.Customer;
import db.Dbconnection;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.table.DefaultTableModel;
/**
 *
 * @author USER
 */
public class Controller {
    
    public static boolean addCustomer(Customer c) throws ClassNotFoundException, SQLException{
      String sql = "INSERT INTO customer VALUES(?,?,?,?)";  
      Connection conn = Dbconnection.getInstance().getConn();
      PreparedStatement pst = conn.prepareStatement(sql);
      pst.setString(1, c.getId());
      pst.setString(2, c.getName());
      pst.setString(3, c.getNic());
      pst.setInt(4, c.getContact());
      
      int status = pst.executeUpdate();
      return status>0;//auto matically return true

     }

    public static boolean updateCustomer(Customer uCustomer) throws ClassNotFoundException, SQLException {
        Connection conn = Dbconnection.getInstance().getConn();
        String sql = "UPDATE customer SET name = ?, nic = ?, contact = ? WHERE id = ?";
        PreparedStatement pst = conn.prepareStatement(sql);
        pst.setString(1, uCustomer.getName());
        pst.setString(2, uCustomer.getNic());
        pst.setInt(3, uCustomer.getContact());
        pst.setString(4, uCustomer.getId());
        
        int afRows = pst.executeUpdate();

     return afRows>0;
    }
    
    public static boolean deleteCustomer(Customer c) throws ClassNotFoundException, SQLException{
        
        Connection conn = Dbconnection.getInstance().getConn();
       String sql = "DELETE FROM customer WHERE id = ?"; 
       PreparedStatement pst = conn.prepareStatement(sql);
       pst.setString(1, c.getId());
       
       int afrows = pst.executeUpdate();
        
        return afrows>0;
        
    }
    
    public static void search(String s, DefaultTableModel dtm) throws ClassNotFoundException, SQLException{
    Connection conn = Dbconnection.getInstance().getConn();
    String sql = "Select * FROM customer WHERE id LIKE ? OR name LIKE ? OR nic LIKE ?";
    PreparedStatement pst = conn.prepareStatement(sql);
    pst.setString(1,"%"+ s +"%");
    pst.setString(2, "%"+ s +"%");
    pst.setString(3, "%"+ s +"%");
    ResultSet rs = pst.executeQuery();
    dtm.setRowCount(0);
    while(rs.next()){
        dtm.addRow(new Object[]{rs.getString("id"),rs.getString("name"), rs.getString("nic"), rs.getInt("contact")});
    }
        
    }
    
}
