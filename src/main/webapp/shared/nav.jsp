<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    String servletPath = request.getServletPath();
    String requestURI = request.getRequestURI();
    
    String activeTrangChu = "";
    String activeSanPham = "";
    
    // Kiểm tra trang hiện tại dựa trên servlet path
    if (servletPath != null) {
        if (servletPath.equals("/trang-chu") || servletPath.contains("trang-chu")) {
            activeTrangChu = "active";
        } else if (servletPath.equals("/san-pham") || servletPath.contains("san-pham")) {
            activeSanPham = "active";
        }
    }
    
    // Fallback: kiểm tra URI nếu servletPath null hoặc rỗng
    if (activeTrangChu.isEmpty() && activeSanPham.isEmpty()) {
        if (requestURI.contains("trang-chu") || requestURI.endsWith("/") || 
            requestURI.equals(request.getContextPath() + "/")) {
            activeTrangChu = "active";
        } else if (requestURI.contains("san-pham")) {
            activeSanPham = "active";
        }
    }
%>
<nav class="navbar navbar-expand-lg bg-primary" data-bs-theme="dark">
  <div class="container">
    <a class="navbar-brand" href="trang-chu">Shoes Store</a>
    <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarColor01" aria-controls="navbarColor01" aria-expanded="false" aria-label="Toggle navigation">
      <span class="navbar-toggler-icon"></span>
    </button>
    <div class="collapse navbar-collapse" id="navbarColor01">
      <ul class="navbar-nav me-auto">
        <li class="nav-item">
          <a class="nav-link <%=activeTrangChu%>" href="trang-chu">Trang chủ </a>
        </li>
        <li class="nav-item">
          <a class="nav-link <%=activeSanPham%>" href="san-pham">Sản phẩm</a>
        </li>         
     
    </div>
  </div>
</nav>