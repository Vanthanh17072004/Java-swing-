/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author thanh
 */
public class nhacc {
    private String maloai,loai,tennhacc,sdt;

    public nhacc(String maloai, String loai, String tennhacc, String sdt) {
        this.maloai = maloai;
        this.loai = loai;
        this.tennhacc = tennhacc;
        this.sdt = sdt;
    }

    public nhacc() {
    }
    

    public nhacc(String loai, String tennhacc, String sdt) {
        this.loai = loai;
        this.tennhacc = tennhacc;
        this.sdt = sdt;
    }

    public String getMaloai() {
        return maloai;
    }

    public void setMaloai(String maloai) {
        this.maloai = maloai;
    }

    public String getLoai() {
        return loai;
    }

    public void setLoai(String loai) {
        this.loai = loai;
    }

    public String getTennhacc() {
        return tennhacc;
    }

    public void setTennhacc(String tennhacc) {
        this.tennhacc = tennhacc;
    }

    public String getSdt() {
        return sdt;
    }

    public void setSdt(String sdt) {
        this.sdt = sdt;
    }

    
    
}
