package dao;

import context.DbContext;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import model.SanPham;

/**
 *
 * @author ADMIN
 */
public class SanPhamDAO {
    
    /**
     * Lấy 6 sản phẩm khuyến mãi, sắp xếp đơn giá tăng dần
     * @return Danh sách 6 sản phẩm khuyến mãi
     */
    public ArrayList<SanPham> getTop6KhuyenMai() {
        ArrayList<SanPham> ds = new ArrayList<>();
        String sql = "SELECT TOP 6 * FROM SanPham WHERE KhuyenMai = 1 ORDER BY DonGia ASC";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        
        try {
            conn = new DbContext().getConnection();
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                ds.add(new SanPham(
                    rs.getInt("MaSP"),
                    rs.getString("TenSP"),
                    rs.getDouble("DonGia"),
                    rs.getString("Hinh"),
                    rs.getInt("MaLoai"),
                    rs.getDate("NgayCapNhat"),
                    rs.getBoolean("KhuyenMai")
                ));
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
    
    /**
     * Lấy danh sách sản phẩm theo mã thể loại
     * @param maLoai Mã thể loại
     * @return Danh sách sản phẩm thuộc thể loại đó
     */
    public ArrayList<SanPham> getByMaLoai(int maLoai) {
        ArrayList<SanPham> ds = new ArrayList<>();
        String sql = "SELECT * FROM SanPham WHERE MaLoai = ?";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        
        try {
            conn = new DbContext().getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, maLoai);
            rs = ps.executeQuery();
            while (rs.next()) {
                ds.add(new SanPham(
                    rs.getInt("MaSP"),
                    rs.getString("TenSP"),
                    rs.getDouble("DonGia"),
                    rs.getString("Hinh"),
                    rs.getInt("MaLoai"),
                    rs.getDate("NgayCapNhat"),
                    rs.getBoolean("KhuyenMai")
                ));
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
    
    /**
     * Đếm số lượng sản phẩm theo mã thể loại
     * @param maLoai Mã thể loại
     * @return Số lượng sản phẩm
     */
    public int countByMaLoai(int maLoai) {
        int count = 0;
        String sql = "SELECT COUNT(*) FROM SanPham WHERE MaLoai = ?";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        
        try {
            conn = new DbContext().getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, maLoai);
            rs = ps.executeQuery();
            if (rs.next()) {
                count = rs.getInt(1);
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
        return count;
    }
}

