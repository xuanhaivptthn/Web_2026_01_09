/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.util.ArrayList;
import java.util.List;
import java.sql.*;

/**
 *
 * @author gmtfarcb
 */
public class XeMayDAO extends dbConnect {

    public List<XeMay> getAll() {
        try {
            List<XeMay> list = new ArrayList<>();
            String sql = "SELECT * FROM XeMay";

            PreparedStatement ps = getConnection().prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            if (!rs.isBeforeFirst()) {
                return null;
            } else {
                while (rs.next()) {
                    XeMay item = new XeMay(
                            rs.getString("MaXe"),
                            rs.getString("TenXe"),
                            rs.getString("BKSXe"),
                            rs.getString("HangXe"),
                            rs.getString("ChuXe"),
                            rs.getInt("NamDangKy")
                    );
                    list.add(item);
                }
                return list;
            }

        } catch (SQLException ex) {
            System.getLogger(XeMayDAO.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return null;
    }

    public XeMay getById(String MaXe) {
        try {
            String sql = "SELECT * FROM XeMay where MaXe=?";

            PreparedStatement ps = getConnection().prepareStatement(sql);
            ps.setString(1, MaXe);
            ResultSet rs = ps.executeQuery();

            if (!rs.isBeforeFirst()) {
                return null;
            } else {
                while (rs.next()) {
                    XeMay item = new XeMay(
                            rs.getString("MaXe"),
                            rs.getString("TenXe"),
                            rs.getString("BKSXe"),
                            rs.getString("HangXe"),
                            rs.getString("ChuXe"),
                            rs.getInt("NamDangKy")
                    );
                    return item;
                }
            }

        } catch (SQLException ex) {
            System.getLogger(XeMayDAO.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return null;
    }

    public List<XeMay> getByName(String TenXe) {
        try {
            List<XeMay> list = new ArrayList<>();
            String sql = "SELECT * FROM XeMay where TenXe=?";

            PreparedStatement ps = getConnection().prepareStatement(sql);
            ps.setString(1, TenXe);
            ResultSet rs = ps.executeQuery();

            if (!rs.isBeforeFirst()) {
                return null;
            } else {
                while (rs.next()) {
                    XeMay item = new XeMay(
                            rs.getString("MaXe"),
                            rs.getString("TenXe"),
                            rs.getString("BKSXe"),
                            rs.getString("HangXe"),
                            rs.getString("ChuXe"),
                            rs.getInt("NamDangKy")
                    );
                    list.add(item);
                }
                return list;
            }

        } catch (SQLException ex) {
            System.getLogger(XeMayDAO.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return null;
    }

    public void deleteById(String MaXe) {
        try {
            String sql = "DELETE FROM XeMay WHERE MaXe=?";
            PreparedStatement ps = dbConnect.getConnection().prepareStatement(sql);
            ps.setString(1, MaXe);
            ps.executeUpdate();

        } catch (SQLException ex) {
            System.getLogger(XeMayDAO.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

    public void addNew(XeMay item) {
        try {
            String sql = "INSERT INTO XeMay(MaXe, TenXe, BKSXe, HangXe, ChuXe, NamDangKy) VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = dbConnect.getConnection().prepareStatement(sql);
            ps.setString(1, item.MaXe);
            ps.setString(2, item.TenXe);
            ps.setString(3, item.BKSXe);
            ps.setString(4, item.HangXe);
            ps.setString(5, item.ChuXe);
            ps.setInt(6, item.NamDangKy);
            ps.executeUpdate();
        } catch (SQLException ex) {
            System.getLogger(XeMayDAO.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

    public void edit(XeMay item) {
        try {
            String sql = "UPDATE XeMay SET TenXe=?, BKSXe=?, HangXe=?, ChuXe=?, NamDangKy=? WHERE MaXe=?";
            PreparedStatement ps = dbConnect.getConnection().prepareStatement(sql);
            ps.setString(6, item.MaXe);
            ps.setString(1, item.TenXe);
            ps.setString(2, item.BKSXe);
            ps.setString(3, item.HangXe);
            ps.setString(4, item.ChuXe);
            ps.setInt(5, item.NamDangKy);
            ps.executeUpdate();
            System.out.println(item.MaXe + " " + item.TenXe + " " + item.BKSXe + " " + item.HangXe + " " + item.ChuXe + " " + item.NamDangKy);
        } catch (SQLException ex) {
            System.getLogger(XeMayDAO.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

    public boolean isExist(XeMay item) {
        try {
            String sql = "SELECT * FROM XeMay WHERE MaXe=?";
            PreparedStatement ps = dbConnect.getConnection().prepareStatement(sql);
            ps.setString(1, item.MaXe);
            ResultSet rs = ps.executeQuery();
            return rs.isBeforeFirst();
        } catch (SQLException ex) {
            System.getLogger(XeMayDAO.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return false;
    }
}
