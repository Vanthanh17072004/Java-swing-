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
import Model.nhacc;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.DriverManager;
import java.util.ArrayList;
public class Daonhacc {
     private Connection conn;
   public Daonhacc(){
        try {
            String url = "jdbc:mysql://localhost:3306/nhanvien";
            String user = "root";
            String password = "";
            conn = DriverManager.getConnection(url, user, password);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
   
    public ArrayList<nhacc> getListnhacc() {
    ArrayList<nhacc> list = new ArrayList<>();
    String sql = "SELECT * FROM tblnhacc";
    try {
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            
            nhacc cc = new nhacc();
             
            cc.setMaloai(rs.getString("ma"));
            cc.setTennhacc(rs.getString("tennhacc"));
            cc.setLoai(rs.getString("loai"));
             cc.setSdt(rs.getString("sdt"));
            
            list.add(cc);
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
    return list;
}
   public void themvt(nhacc cc) {
    String sql = " INSERT INTO `tblnhacc`(`loai`, `ma`, `tennhacc`, `sdt`)  VALUES (  ?,?,?,?)";
    try (PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setString(2, cc.getMaloai());
        ps.setString(3, cc.getTennhacc());
        ps.setString(1, cc.getLoai());
        ps.setString(4, cc.getSdt());
        ps.executeUpdate();
        System.out.println("thêm thanh công ");
    } catch (Exception e) {
        e.printStackTrace();
    }
}
   public void xoanhacc(String manhacc){
    String sql = "DELETE FROM `tblnhacc` WHERE ma=?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql); 
             
             ps.setString(1,manhacc);
             ps.executeUpdate();
               
             System.out.println("xóa thành công");    
        } catch (Exception e) {
            e.printStackTrace();
        }
}
   
   
   
    public ArrayList<nhacc> timkiemtencc(String Name){ //tham số đầu vào
       ArrayList<nhacc> list = new ArrayList<>();
    String sql="SELECT * FROM tblnhacc WHERE `tennhacc` LIKE ?";
    try {
        
          PreparedStatement ps = conn.prepareStatement(sql); 
          ps.setString(1,"%"+Name+"%");
          ResultSet rs = ps.executeQuery();
          while(rs.next()){
               nhacc n = new nhacc();
               
                n.setMaloai(rs.getString("ma"));
                n.setTennhacc(rs.getString("tennhacc"));
                n.setLoai(rs.getString("loai"));
                   n.setSdt(rs.getString("sdt"));
              
                
                
                list.add(n);
            
        
          }
        
    } catch (Exception e) {
        e.printStackTrace();
    }
        
       return list;
   }
    
    
    public boolean isLoaiExists(String loai) throws SQLException {
        // Kiểm tra xem loại có tồn tại trong bảng nhà cung cấp
        String query = "SELECT COUNT(*) FROM tblnhacc WHERE loai = ?";
        try (PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, loai);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0; 
            }
        }
       
        return false;
    }
    
    public static void main(String[] args) {
        
        }
    
   
}



