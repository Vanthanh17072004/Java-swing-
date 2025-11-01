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
import Model.Vattu;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class DAOvt {
    private Connection conn;

    public DAOvt() {
        try {
            String url = "jdbc:mysql://localhost:3306/nhanvien";
            String user = "root";
            String password = "";
            conn = DriverManager.getConnection(url, user, password);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

   public ArrayList<Vattu> getListvt() {
    ArrayList<Vattu> list = new ArrayList<>();
    String sql = "SELECT * FROM tbvattu"; 
    try {
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
          
            Vattu vt = new Vattu();
            vt.setId(rs.getInt("id")); 
            vt.setMavattu(rs.getString("mavt"));
            vt.setTen(rs.getString("ten"));
            vt.setLoai(rs.getString("loai"));
            vt.setSoluong(rs.getInt("soluong")); 
            vt.setGia(rs.getInt("gia")); 
            
            list.add(vt);
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
    return list;
}
   public void addvt(Vattu n){
    String sql = "INSERT INTO `tbvattu`(`id`, `mavt`, `ten`, `loai`, `soluong`, `gia`) VALUES" + "  (?,?,?,?,?,?)";
            
        try {
            PreparedStatement ps = conn.prepareStatement(sql); 
        
                ps.setInt(1, n.getId());
                ps.setString(2,n.getMavattu());
                 ps.setString(3,n.getTen());
                  ps.setString(4,n.getLoai());
                    ps.setInt(5,n.getSoluong());
                   ps.setInt(6,n.getGia());
                    ps.executeUpdate();
                    
        } catch (Exception e) {
            e.printStackTrace();
        }
   }
   public void xoaVT(int id){
    String sql = "DELETE FROM `tbvattu` WHERE ID=?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql); 
     
             ps.setInt(1,id);
              ps.executeUpdate();
               
                    
        } catch (Exception e) {
            e.printStackTrace();
        }
}
    public ArrayList<Vattu> timkiemName(String Name){
       ArrayList<Vattu> list = new ArrayList<>();
    String sql="SELECT * FROM tbvattu WHERE `mavt` LIKE ? ";
    try {
        
          PreparedStatement ps = conn.prepareStatement(sql); 
          ps.setString(1,"%"+Name+"%"); 
          ResultSet rs = ps.executeQuery();
          while(rs.next()){
               Vattu n = new Vattu();
                n.setId(rs.getInt("id")); 
                n.setMavattu(rs.getString("mavt"));
                n.setTen(rs.getString("ten"));
                n.setLoai(rs.getString("loai"));
                n.setSoluong(rs.getInt("soluong"));
                n.setGia(rs.getInt("Gia"));
                
                
                list.add(n);
            
        
          }
        
    } catch (Exception e) {
        e.printStackTrace();
    }
        
       return list;
   }
    
   // bắt lỗi khóa chính bảng vật tư vs bảng cung cấp
    public boolean isLoaiExists(String loai) throws SQLException {
        // Kiểm tra xem loại có tồn tại trong bảng nhà cung cấp
        String query = "SELECT COUNT(*) FROM tblnhacc WHERE loai = ?";
        try (PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, loai);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {//true 
                return rs.getInt(1) > 0; // Nếu có ít nhất 1 bản ghi thì tồn tại
            }
        }
        // Nếu không có bản ghi nào được tìm thấy, trả về false
        return false;
    }
    
    
    
    
    
    
     
   
    public static void main(String[] args) {
        DAOvt dao = new DAOvt();
        ArrayList<Vattu> employees = dao.getListvt();
        for (Vattu vt : employees) {
            System.out.println(vt); 
        }
    }
    
}


