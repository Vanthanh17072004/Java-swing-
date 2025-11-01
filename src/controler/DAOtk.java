/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controler;

import Model.Taikhoan;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

/**
 *
 * @author thanh
 */
public class DAOtk {
    
    private Connection conn;

    public DAOtk() {
        try {
            String url = "jdbc:mysql://localhost:3306/nhanvien";
            String user = "root";
            String password = "";
            conn = DriverManager.getConnection(url, user, password);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public ArrayList<Taikhoan> getlisttk() {
    ArrayList<Taikhoan> list = new ArrayList<>();
    String sql = "SELECT * FROM tbltaikhoan"; 
    try {
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
          
            Taikhoan tk = new Taikhoan();
            tk.setNhanvien(rs.getString("ten")); 
            tk.setMatkhau(rs.getString("password"));
            tk.setTaikhoan(rs.getString("username"));
            tk.setManv(rs.getString("manv"));
             tk.setChucvu(rs.getString("Chức vụ"));
          
            list.add(tk);
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
    return list;
}
     public void addtk(Taikhoan n){
    String sql = "INSERT INTO `tbltaikhoan`(`username`, `password`, `ten`,`manv`,`Chức vụ`) VALUES (?,?,?,?,?)";
            
        try {
            PreparedStatement ps = conn.prepareStatement(sql); 
        
               
                ps.setString(1,n.getTaikhoan());
                 ps.setString(2,n.getMatkhau());
                  ps.setString(3,n.getNhanvien());
                  ps.setString(4, n.getManv());
                   ps.setString(5, n.getChucvu());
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
     
   public void xoatk(String username) {
    String sql = "DELETE FROM `tbltaikhoan` WHERE username=?";
    try {
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, username);
        
        int rowsAffected = ps.executeUpdate();
        if (rowsAffected > 0) {
            System.out.println("Xóa tài khoản thành công");
        } else {
            System.out.println("Không tìm thấy tài khoản để xóa");
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
}
     
     
    
public void updateTk(Taikhoan tk) {
    // Câu lệnh SQL yêu cầu 5 tham số
    String sql = "UPDATE tbltaikhoan SET password = ?, ten = ?, manv = ?, `Chức vụ` = ? WHERE `username` = ?";
    try {
        PreparedStatement ps = conn.prepareStatement(sql);
        
        // Thiết lập các tham số cho PreparedStatement theo đúng thứ tự
        ps.setString(1, tk.getMatkhau()); // password
        ps.setString(2, tk.getNhanvien()); // ten
        ps.setString(3, tk.getManv()); // manv
        ps.setString(4, tk.getChucvu()); // Chức vụ
        ps.setString(5, tk.getTaikhoan()); // username (dùng để điều kiện WHERE)
        
        // Thực hiện cập nhật
        ps.executeUpdate();
        
    } catch (Exception e) {
        e.printStackTrace();
    }
}
    
     public static void main(String[] args) {
         DAOtk dao = new DAOtk();
        ArrayList<Taikhoan> employees = dao.getlisttk();
        for (Taikhoan tk : employees) {
            System.out.println(tk); 
    }
}
}
