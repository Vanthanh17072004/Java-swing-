/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author thanh
 */
public class Taikhoan {
    private String nhanvien;
    private String taikhoan;
    private String matkhau;
    private String manv;
    private String chucvu;

    public Taikhoan(String nhanvien, String taikhoan, String matkhau, String manv, String chucvu) {
        this.nhanvien = nhanvien;
        this.taikhoan = taikhoan;
        this.matkhau = matkhau;
        this.manv = manv;
        this.chucvu = chucvu;
    }

    public Taikhoan() {
    }

    public Taikhoan(String nhanvien, String matkhau, String manv, String chucvu) {
        this.nhanvien = nhanvien;
        this.matkhau = matkhau;
        this.manv = manv;
        this.chucvu = chucvu;
    }

    public String getNhanvien() {
        return nhanvien;
    }

    public void setNhanvien(String nhanvien) {
        this.nhanvien = nhanvien;
    }

    public String getTaikhoan() {
        return taikhoan;
    }

    public void setTaikhoan(String taikhoan) {
        this.taikhoan = taikhoan;
    }

    public String getMatkhau() {
        return matkhau;
    }

    public void setMatkhau(String matkhau) {
        this.matkhau = matkhau;
    }

    public String getManv() {
        return manv;
    }

    public void setManv(String manv) {
        this.manv = manv;
    }

    public String getChucvu() {
        return chucvu;
    }

    public void setChucvu(String chucvu) {
        this.chucvu = chucvu;
    }

   
}
