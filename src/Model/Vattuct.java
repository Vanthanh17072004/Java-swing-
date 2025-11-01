/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author thanh
 */
public class Vattuct {
    private int id;
    private String mavt;
    private int soluong;
    private int gia;

    public Vattuct() {
    }

    public Vattuct(int id, String mavt, int soluong, int gia) {
        this.id = id;
        this.mavt = mavt;
        this.soluong = soluong;
        this.gia = gia;
    }

    public Vattuct(String mavt, int soluong, int gia) {
        this.mavt = mavt;
        this.soluong = soluong;
        this.gia = gia;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMavt() {
        return mavt;
    }

    public void setMavt(String mavt) {
        this.mavt = mavt;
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
    

}