/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package minh.qlhocvien;

/**
 *
 * @author MSI
 */
public class HocVien {
    private String maHV;
    private String tenHV;
    private String email;
    private String maTinh;
    private String gioiTinh;

    public HocVien() {
    }

    public HocVien(String maHV, String tenHV, String email, String maTinh, String gioiTinh) {
        this.maHV = maHV;
        this.tenHV = tenHV;
        this.email = email;
        this.maTinh = maTinh;
        this.gioiTinh = gioiTinh;
    }

    public String getMaHV() {
        return maHV;
    }

    public String getTenHV() {
        return tenHV;
    }

    public String getEmail() {
        return email;
    }

    public String getMaTinh() {
        return maTinh;
    }

    public String getGioiTinh() {
        return gioiTinh;
    }

    public void setMaHV(String maHV) {
        this.maHV = maHV;
    }

    public void setTenHV(String tenHV) {
        this.tenHV = tenHV;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setMaTinh(String maTinh) {
        this.maTinh = maTinh;
    }

    public void setGioiTinh(String gioiTinh) {
        this.gioiTinh = gioiTinh;
    }
    
}
