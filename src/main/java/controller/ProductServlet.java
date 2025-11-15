package controller;

import dao.SanPhamDAO;
import dao.TheLoaiDAO;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author ADMIN
 */
@WebServlet(name = "ProductServlet", urlPatterns = {"/san-pham"})
public class ProductServlet extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        
        TheLoaiDAO tlDAO = new TheLoaiDAO();
        SanPhamDAO spDAO = new SanPhamDAO();
        
        // Lấy mã loại từ request, mặc định = 1 (Tập luyện) nếu không có
        int maLoai = request.getParameter("maloai") == null ? 1 : Integer.parseInt(request.getParameter("maloai"));
        
        // Lấy thông tin thể loại được chọn
        model.TheLoai theLoai = tlDAO.getByMaLoai(maLoai);
        String tenLoai = (theLoai != null) ? theLoai.getTenLoai() : "Tập luyện";
        
        // Đếm số lượng sản phẩm
        int soLuong = spDAO.countByMaLoai(maLoai);
        
        // Gửi dữ liệu cho JSP
        request.setAttribute("dsTheLoai", tlDAO.getAll());
        request.setAttribute("dsSanPham", spDAO.getByMaLoai(maLoai));
        request.setAttribute("tenLoai", tenLoai);
        request.setAttribute("soLuong", soLuong);
        request.setAttribute("maLoaiHienTai", Integer.valueOf(maLoai));
        
        request.getRequestDispatcher("product.jsp").forward(request, response);
    }

    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "ProductServlet - Hiển thị sản phẩm theo thể loại";
    }
}

