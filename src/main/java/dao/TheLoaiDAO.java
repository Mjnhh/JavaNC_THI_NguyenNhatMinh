package dao;

import context.DbContext;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import model.TheLoai;

/**
 *
 * @author ADMIN
 */
public class TheLoaiDAO {
    
    public ArrayList<TheLoai> getAll() {
        ArrayList<TheLoai> ds = new ArrayList<>();
        String sql = "SELECT * FROM TheLoai";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        
        try {
            conn = new DbContext().getConnection();
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                ds.add(new TheLoai(rs.getInt("MaLoai"), rs.getString("TenLoai")));
            }
        } catch (Exception ex) {
            System.out.println("Loi: " + ex.toString());
        } finally {
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
                if (conn != null) conn.close();
            } catch (Exception e) {
                System.out.println("Loi dong ket noi: " + e.toString());
            }
        }
        return ds;
    }
    
    public TheLoai getByMaLoai(int maLoai) {
        TheLoai theLoai = null;
        String sql = "SELECT * FROM TheLoai WHERE MaLoai = ?";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        
        try {
            conn = new DbContext().getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, maLoai);
            rs = ps.executeQuery();
            if (rs.next()) {
                theLoai = new TheLoai(rs.getInt("MaLoai"), rs.getString("TenLoai"));
            }
        } catch (Exception ex) {
            System.out.println("Loi: " + ex.toString());
        } finally {
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
                if (conn != null) conn.close();
            } catch (Exception e) {
                System.out.println("Loi dong ket noi: " + e.toString());
            }
        }
        return theLoai;
    }
}

