/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author thanh
 */

public class Vattu {
    private int id,soluong,gia;
    private String mavattu,ten,loai;

    public Vattu() {
    }
    

    public Vattu(int soluong, int gia, String mavattu, String ten, String loai) {
        this.soluong = soluong;
        this.gia = gia;
        this.mavattu = mavattu;
        this.ten = ten;
        this.loai = loai;
    }

    public Vattu(int id, int soluong, int gia, String mavattu, String ten, String loai) {
        this.id = id;
        this.soluong = soluong;
        this.gia = gia;
        this.mavattu = mavattu;
        this.ten = ten;
        this.loai = loai;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getSoluong() {
        return soluong;
    }

    public void setSoluong(int soluong) {
        this.soluong = soluong;
    }

    public int getGia() {
        return gia;
    }

    public void setGia(int gia) {
        this.gia = gia;
    }

    public String getMavattu() {
        return mavattu;
    }

    public void setMavattu(String mavattu) {
        this.mavattu = mavattu;
    }

    public String getTen() {
        return ten;
    }

    public void setTen(String ten) {
        this.ten = ten;
    }

    public String getLoai() {
        return loai;
    }

    public void setLoai(String loai) {
        this.loai = loai;
    }
    
    
}
