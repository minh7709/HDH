/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package minh.qlhocvien;
import java.sql.*;
import java.util.*;
import minh.qlhocvien.HocVien;
import minh.qlhocvien.Tinh;
/**
 *
 * @author MSI
 */
public class DAO {
    public static List<HocVien> getAllHocVien(){
        List<HocVien> res = new ArrayList<>();
        String sql = "SELECT * FROM HOCVIEN";
        try(Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql);){
            while(rs.next()){
                res.add(new HocVien(
                        rs.getNString("MAHV"),
                        rs.getNString("HOTEN"),
                        rs.getNString("EMAIL"),
                        rs.getNString("MATINH"),
                        rs.getNString("GIOITINH")
                ));
            }
           
        } catch (SQLException e){
            e.printStackTrace();
        }
        return res;
    }
    public static boolean addHocVien(HocVien h){
        String sql = "INSERT INTO HOCVIEN (MAHV, HOTEN, EMAIL, MATINH, GIOITINH) VALUES (?, ?, ?, ?, ?)";
        try(Connection con = DBConnection.getConnection();
            PreparedStatement st = con.prepareStatement(sql)){
            st.setString(1, h.getMaHV());
            st.setString(2, h.getTenHV());
            st.setString(3, h.getEmail());
            st.setString(4, h.getMaTinh());
            st.setString(5, h.getGioiTinh());
            return st.executeUpdate() > 0;
            
        } catch (SQLException e){
            e.printStackTrace();
            return false;
        }
    }
    public static boolean updateHocVien(HocVien h){
        String sql = "UPDATE HOCVIEN SET HOTEN = ?, EMAIL = ?, MATINH = ?, GIOITINH = ? WHERE MAHV = ?";
        try(Connection con = DBConnection.getConnection();
            PreparedStatement st = con.prepareStatement(sql)){
            st.setString(5, h.getMaHV());
            st.setString(1, h.getTenHV());
            st.setString(2, h.getEmail());
            st.setString(3, h.getMaTinh());
            st.setString(4, h.getGioiTinh());
            return st.executeUpdate() > 0;
            
        } catch (SQLException e){
            e.printStackTrace();
            return false;
        }
    }
    public static boolean delecteHocVien(String s){
        String sql = "delete from HOCVIEN where MAHV = ?";
        try(Connection con = DBConnection.getConnection();
            PreparedStatement st = con.prepareStatement(sql)){
            st.setString(1, s);
            return st.executeUpdate() > 0;
            
        } catch (SQLException e){
            e.printStackTrace();
            return false;
        }
    }
    public static Map<String, Tinh> getAllTinh(){
        Map<String,Tinh> res = new HashMap<>();
        String sql = "SELECT * FROM TINH";
        try(Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql);){
            
            while(rs.next()){
                res.put(rs.getNString("MATINH"), new Tinh(
                        rs.getNString("MATINH"),
                        rs.getNString("TENTINH")
                ));
            }
           
        } catch (SQLException e){
            e.printStackTrace();
        }
        return res;
    }
    public static HocVien findHocVien(String ma){
        String sql = "select * from HOCVIEN where MAHV = ?";
        HocVien h = null;
        try(Connection con = DBConnection.getConnection();
            PreparedStatement st = con.prepareStatement(sql)){
            st.setString(1, ma);
            ResultSet rs = st.executeQuery();
            while(rs.next()){
                h = new HocVien(rs.getNString("MAHV"),
                        rs.getNString("HOTEN"),
                        rs.getNString("EMAIL"),
                        rs.getNString("MATINH"),
                        rs.getNString("GIOITINH"));
            }
            return h;
        } catch (SQLException e){
            e.printStackTrace();
            return null;
        }
    }
}
