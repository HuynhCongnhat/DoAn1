package vn.quynhon.phongtro.controller;

import vn.quynhon.phongtro.dao.UserDao;
import vn.quynhon.phongtro.model.User;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet(name = "LoginServlet", urlPatterns = {"/login"})
public class LoginServlet extends HttpServlet {

    // Khi người dùng gõ link /login -> Hiện trang đăng nhập
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("login.jsp").forward(request, response);
    }

    // Khi người dùng bấm nút "Đăng nhập" ở Form -> Xử lý
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // 1. Lấy dữ liệu từ form
        String u = request.getParameter("user"); // name="user" bên jsp
        String p = request.getParameter("pass"); // name="pass" bên jsp
        
        // 2. Gọi DAO kiểm tra
        UserDao dao = new UserDao();
        User a = dao.checkLogin(u, p);
        
        if (a == null) {
            // Đăng nhập thất bại
            request.setAttribute("mess", "Sai tên đăng nhập hoặc mật khẩu!");
            request.getRequestDispatcher("login.jsp").forward(request, response);
        } else {
            // Đăng nhập thành công
            
            // 3. Tạo Session để lưu phiên đăng nhập (Giữ trạng thái đã login)
            HttpSession session = request.getSession();
            session.setAttribute("account", a); // Lưu đối tượng User vào session tên "account"
            
            // 4. Phân quyền và chuyển trang (Redirect)
            // Nếu là Admin -> vào trang Admin, còn lại về Trang chủ
            if (a.getRole().equals("ADMIN")) {
                 // Chưa có trang admin thì tạm thời về home luôn, sau này sửa thành response.sendRedirect("admin");
                 response.sendRedirect("home"); 
            } else {
                response.sendRedirect("home");
            }
        }
    }
}