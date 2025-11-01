/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controler;

import Model.Hoadon;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.DriverManager;
import java.util.ArrayList;

/**
 *
 * @author thanh
 */
public class DAOhd {
     private java.sql.Connection conn;
            
     public DAOhd() {
        try {
            String url = "jdbc:mysql://localhost:3306/nhanvien";
            String user = "root";
            String password = "";
            conn = DriverManager.getConnection(url, user, password);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static void main(String[] args) {
        new DAOhd();
    }
    public ArrayList<Hoadon> getListhd() {
    ArrayList<Hoadon> list = new ArrayList<>();
    String sql = "SELECT * FROM tblhoadon"; 
    try {
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
              Hoadon hd = new Hoadon();
              hd.setMahoadon(rs.getInt("id"));
              hd.setTenkh(rs.getString("tenkh"));
              hd.setNgaydat(rs.getString("ngaydat"));
              hd.setThanhtien(rs.getInt("thanh tien"));
              hd.setSdt(rs.getString("sdt"));
              
              list.add(hd);
            
            
           
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
    return list;
}
     public void xoaHD(int id){
    String sql = "DELETE FROM `tblhoadon` WHERE ID=?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql); 
     
             ps.setInt(1,id);
              ps.executeUpdate();
               
                    
        } catch (Exception e) {
            e.printStackTrace();
        }
}
    public void themhd(Hoadon hd) {
    String sql = "INSERT INTO `tblhoadon`(`id`, `tenkh`, `ngaydat`, `thanh tien`, `sdt`) VALUES (?,?, ?,?,?)";
    
    try (PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setInt(1, hd.getMahoadon());
        ps.setString(2, hd.getTenkh()); 
        ps.setString(3, hd.getNgaydat());
         ps.setInt(4,hd.getThanhtien() );
          ps.setString(5,hd.getSdt() );
         
        
        ps.executeUpdate();
    } catch (Exception e) {
        System.err.println("Lỗi SQL: " + e.getMessage());
    }
}
     public ArrayList<Hoadon> timkiem(String ngay1 , String ngay2){
       ArrayList<Hoadon> list = new ArrayList<>();
    String sql="SELECT * FROM tblhoadon WHERE `ngaydat` BETWEEN ? AND ?";
    try {
        
          PreparedStatement ps = conn.prepareStatement(sql); 
        ps.setString(1, ngay1);
        ps.setString(2, ngay2);

          
          ResultSet rs = ps.executeQuery();
          while(rs.next()){
              Hoadon hd = new Hoadon();
              hd.setMahoadon(rs.getInt("id"));
              hd.setTenkh(rs.getString("tenkh"));
              hd.setNgaydat(rs.getString("ngaydat"));
              hd.setThanhtien(rs.getInt("thanh tien"));
                 hd.setSdt(rs.getString("sdt")); 
                
                list.add(hd);
            
        
          }
        
    } catch (Exception e) {
        e.printStackTrace();
    }
        
       return list;
   }
   }

