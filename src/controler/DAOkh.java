/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controler;

/**
 *
 * @author thanh
 */
import Model.Khachhang;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
public class DAOkh {
     private Connection conn;
    public DAOkh() {
        try {
            String url = "jdbc:mysql://localhost:3306/nhanvien";
            String user = "root";
            String password = "";
            conn = DriverManager.getConnection(url, user, password);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public ArrayList<Khachhang> getlistkh() {
    ArrayList<Khachhang> list = new ArrayList<>();
    String sql = "SELECT * FROM tbkhachhang"; 
    try {
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
          
            Khachhang kh = new Khachhang();
            kh.setMakh(rs.getInt("makh")); 
            kh.setTenkh(rs.getString("tenkh"));
            kh.setSdt(rs.getString("sdt"));
            kh.setDiachi(rs.getString("diachi"));
            kh.setNgaymua(rs.getString("ngaymua"));
            kh.setThanhtien(rs.getInt("thanhtien")); 
        
           
            list.add(kh);
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
    return list;
}
     public void addkh(Khachhang n){
    String sql = "INSERT INTO `tbkhachhang`(`makh`, `tenkh`, `sdt`, `diachi`, `thanhtien`, `ngaymua`) VALUES (?,?,?,?,?,?)";
            
        try {
            PreparedStatement ps = conn.prepareStatement(sql); 
        
                 ps.setInt(1, n.getMakh());
                ps.setString(2,n.getTenkh());
                 ps.setString(3,n.getSdt());
                  ps.setString(4,n.getDiachi());
                   ps.setInt(5, n.getThanhtien());
                   ps.setString(6, n.getNgaymua());
                    int rowsAffected = ps.executeUpdate();
        if (rowsAffected > 0) {
            System.out.println("Thêm tài khoản thành công");
        } else {
            System.out.println("Thêm tài khoản thất bại");
        }
                 
        } catch (Exception e) {
            e.printStackTrace();
        }
   }
     
   public void xoaKH(int makh){
    String sql = "DELETE FROM `tbkhachhang` WHERE makh=?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql); 
     
             ps.setInt(1,makh);
              ps.executeUpdate();
               
                    
        } catch (Exception e) {
            e.printStackTrace();
        }
}
   public ArrayList<Khachhang> timkiemkh(String Name){
       ArrayList<Khachhang> list = new ArrayList<>();
    String sql="SELECT * FROM tbkhachhang WHERE `tenkh` LIKE ?";  
    try {
        
          PreparedStatement ps = conn.prepareStatement(sql); 
          ps.setString(1,"%"+Name+"%");
          ResultSet rs = ps.executeQuery();
          while(rs.next()){
            Khachhang n = new Khachhang();
            n.setMakh(rs.getInt("makh")); 
            n.setTenkh(rs.getString("tenkh"));
            n.setSdt(rs.getString("sdt"));
            n.setDiachi(rs.getString("diachi"));
            n.setNgaymua(rs.getString("ngaymua"));
            n.setThanhtien(rs.getInt("thanhtien")); 
                
                
                list.add(n);
            
        
          }
        
    } catch (Exception e) {
        e.printStackTrace();
    }
        
       return list;
   }
     
     
     
}
