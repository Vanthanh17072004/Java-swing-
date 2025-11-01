/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controler;

/**
 *
 * @author thanh
 */
import java.sql.SQLException;
import Model.Nhanvienvt;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
public class DAOnvvt {
     private Connection conn;
     
     
     public DAOnvvt() {
        try {
            String url = "jdbc:mysql://localhost:3306/nhanvien";
            String user = "root";
            String password = "";
            conn = DriverManager.getConnection(url, user, password);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
      public ArrayList<Nhanvienvt> getListnvvt() {
        ArrayList<Nhanvienvt> list = new ArrayList<>();
        String sql = "SELECT * FROM nhanvien"; // Corrected SQL query
        try {
            PreparedStatement ps = conn.prepareStatement(sql); // Correct method call
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Nhanvienvt n = new Nhanvienvt();
                
                n.setManv(rs.getString("manv"));
                n.setTen(rs.getString("Họ và tên"));
                n.setTuoi(rs.getInt("Tuổi"));
                n.setSdt(rs.getString("Sdt"));
                n.setChucvu(rs.getString("Chức vụ"));
                 n.setLuong(rs.getInt("Luong"));
                
                
                list.add(n);
            
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list; //
    }
       public void addnvvt(Nhanvienvt n){
    String sql = "INSERT INTO `nhanvien`(`manv`, `Họ và tên`, `Tuổi`, `Chức vụ`, `Sdt`, `Luong`)   VALUES" + "(?,?,?,?,?,?)";
        try {
            PreparedStatement ps = conn.prepareStatement(sql); 
        
              
                ps.setString(1,n.getManv());
                 ps.setString(2,n.getTen());
                  ps.setInt(3,n.getTuoi());
                   ps.setString(4,n.getChucvu());
                    ps.setString(5,n.getSdt());
                   ps.setInt(6,n.getLuong());
                    ps.executeUpdate();
                    
        } catch (Exception e) {
            e.printStackTrace();
        }
}
       
       public void xoanv(String ma){
    String sql = "DELETE FROM `nhanvien` WHERE manv=?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql); 
     
             ps.setString(1,ma);
              ps.executeUpdate();
               
                    
        } catch (Exception e) {
            e.printStackTrace();
        }
}
       
       
       public ArrayList<Nhanvienvt> timkiemName(String Name){
       ArrayList<Nhanvienvt> list = new ArrayList<>();
    String sql="SELECT * FROM nhanvien WHERE `manv` LIKE ?";
    try {
        
          PreparedStatement ps = conn.prepareStatement(sql); 
          ps.setString(1,"%"+Name+"%");
          ResultSet rs = ps.executeQuery();
          while(rs.next()){
               Nhanvienvt n = new Nhanvienvt();
               
                n.setManv(rs.getString("manv"));
                n.setTen(rs.getString("Họ và tên"));
                n.setTuoi(rs.getInt("Tuổi"));
                n.setSdt(rs.getString("Sdt"));
                n.setChucvu(rs.getString("Chức vụ"));
                 n.setLuong(rs.getInt("Luong"));
                
                list.add(n);
            
        
          }
        
    } catch (Exception e) {
        e.printStackTrace();
    }
        
       return list;
   }
  

       
       
    
    

     public static void main(String[] args) {
        DAOnvvt dao = new DAOnvvt();
        ArrayList<Nhanvienvt> employees = dao.getListnvvt();
        for (Nhanvienvt nv : employees) {
            System.out.println(nv); // Print or use the employee object
        }
    }
}
