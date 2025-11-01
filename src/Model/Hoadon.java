/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author thanh
 */
public class Hoadon {
    
    private String tenkh;
    private String sdt;
    private String ngaydat;
    private int mahoadon;
    private int thanhtien;

    public Hoadon(String tenkh, String sdt, String ngaydat, int mahoadon, int thanhtien) {
        this.tenkh = tenkh;
        this.sdt = sdt;
        this.ngaydat = ngaydat;
        this.mahoadon = mahoadon;
        this.thanhtien = thanhtien;
    }

    public Hoadon(String tenkh, String sdt, String ngaydat, int thanhtien) {
        this.tenkh = tenkh;
        this.sdt = sdt;
        this.ngaydat = ngaydat;
        this.thanhtien = thanhtien;
    }

    public Hoadon() {
    }

    public String getTenkh() {
        return tenkh;
    }

    public void setTenkh(String tenkh) {
        this.tenkh = tenkh;
    }

    public String getSdt() {
        return sdt;
    }

    public void setSdt(String sdt) {
        this.sdt = sdt;
    }

    public String getNgaydat() {
        return ngaydat;
    }

    public void setNgaydat(String ngaydat) {
        this.ngaydat = ngaydat;
    }

    public int getMahoadon() {
        return mahoadon;
    }

    public void setMahoadon(int mahoadon) {
        this.mahoadon = mahoadon;
    }

    public int getThanhtien() {
        return thanhtien;
    }

    public void setThanhtien(int thanhtien) {
        this.thanhtien = thanhtien;
    }

    

   
}
