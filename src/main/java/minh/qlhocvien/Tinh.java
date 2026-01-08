/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package minh.qlhocvien;

/**
 *
 * @author MSI
 */
public class Tinh {
    private String tenTinh;
    private String maTinh;

    public Tinh(String maTinh, String tenTinh) {
        this.tenTinh = tenTinh;
        this.maTinh = maTinh;
    }
    public Tinh(){}

    public String getTenTinh() {
        return tenTinh;
    }

    public String getMaTinh() {
        return maTinh;
    }

    public void setTenTinh(String tenTinh) {
        this.tenTinh = tenTinh;
    }

    public void setMaTinh(String maTinh) {
        this.maTinh = maTinh;
    }
    public String toString(){
        return this.tenTinh;
    }
}
