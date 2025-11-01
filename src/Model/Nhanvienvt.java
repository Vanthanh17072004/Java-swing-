/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author thanh
 */
public class Nhanvienvt {
      private int tuoi,luong;
      private String manv,ten,chucvu,sdt;

    public Nhanvienvt() {
    }

    public Nhanvienvt(int tuoi, int luong, String manv, String ten, String chucvu, String sdt) {
        this.tuoi = tuoi;
        this.luong = luong;
        this.manv = manv;
        this.ten = ten;
        this.chucvu = chucvu;
        this.sdt = sdt;
    }

    public Nhanvienvt(int tuoi, int luong, String ten, String chucvu, String sdt) {
        this.tuoi = tuoi;
        this.luong = luong;
        this.ten = ten;
        this.chucvu = chucvu;
        this.sdt = sdt;
    }

    public int getTuoi() {
        return tuoi;
    }

    public void setTuoi(int tuoi) {
        this.tuoi = tuoi;
    }

    public int getLuong() {
        return luong;
    }

    public void setLuong(int luong) {
        this.luong = luong;
    }

    public String getManv() {
        return manv;
    }

    public void setManv(String manv) {
        this.manv = manv;
    }

    public String getTen() {
        return ten;
    }

    public void setTen(String ten) {
        this.ten = ten;
    }

    public String getChucvu() {
        return chucvu;
    }

    public void setChucvu(String chucvu) {
        this.chucvu = chucvu;
    }

    public String getSdt() {
        return sdt;
    }

    public void setSdt(String sdt) {
        this.sdt = sdt;
    }

    
}
