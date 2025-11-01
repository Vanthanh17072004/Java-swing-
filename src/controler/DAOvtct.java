/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controler;
import Model.Vattuct;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.DriverManager;
import java.util.ArrayList;

/**
 *
 * @author thanh
 */
public class DAOvtct {
    private Connection conn;
   public DAOvtct() {
        try {
            String url = "jdbc:mysql://localhost:3306/nhanvien";
            String user = "root";
            String password = "";
            conn = DriverManager.getConnection(url, user, password);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
   
    public ArrayList<Vattuct> getListvtct() {
    ArrayList<Vattuct> list = new ArrayList<>();
    String sql = "SELECT * FROM tblvtct";
    try {
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            
            Vattuct vt = new Vattuct();
              vt.setId(rs.getInt("id"));
            vt.setMavt(rs.getString("Mã vật tư"));
            vt.setSoluong(rs.getInt("Số lượng"));
            vt.setGia(rs.getInt("Gia"));
            
            list.add(vt);
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
    return list;
}
   public void themvt(Vattuct vt) {
    String sql = " INSERT INTO `tblvtct`(`id`, `Mã vật tư`, `Số lượng`, `Gia`)  VALUES ( ?, ?,?,?)";
    try (PreparedStatement ps = conn.prepareStatement(sql)) {
         ps.setInt(1, vt.getId());
        ps.setString(2, vt.getMavt());
        ps.setInt(3, vt.getSoluong());
        ps.setInt(4, vt.getGia());
        ps.executeUpdate();
        System.out.println("thêm thanh công ");
    } catch (Exception e) {
        e.printStackTrace();
    }
}
   public void xoaVT(int id){
    String sql = "DELETE FROM `tblvtct` WHERE `id`=?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql); 
             
             ps.setInt(1,id);
              ps.executeUpdate();
               
             System.out.println("xóa thành công");    
        } catch (Exception e) {
            e.printStackTrace();
        }
}
   
   
    public static void main(String[] args) {
        new DAOvtct();
    }
}
