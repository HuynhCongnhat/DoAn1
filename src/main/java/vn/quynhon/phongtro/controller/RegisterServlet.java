package vn.quynhon.phongtro.controller;

import vn.quynhon.phongtro.dao.UserDao;
import vn.quynhon.phongtro.model.User;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    // Hiện trang đăng ký
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        request.getRequestDispatcher("register.jsp").forward(request, response);
    }

    // Xử lý khi bấm nút Đăng ký
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        request.setCharacterEncoding("UTF-8"); // Để lấy tiếng Việt không lỗi
        
        String user = request.getParameter("user");
        String pass = request.getParameter("pass");
        String re_pass = request.getParameter("re_pass");
        String fullname = request.getParameter("fullname");
        String phone = request.getParameter("phone");
        String role = request.getParameter("role"); // Lấy role: RENTER hoặc LANDLORD

        // Validate cơ bản
        if (!pass.equals(re_pass)) {
            request.setAttribute("mess", "Mật khẩu nhập lại không khớp!");
            request.getRequestDispatcher("register.jsp").forward(request, response);
        } else {
            UserDao dao = new UserDao();
            User a = dao.checkAccountExist(user);
            
            if (a == null) {
                // Được phép đăng ký
                dao.signup(user, pass, fullname, phone, role);
                // Đăng ký xong chuyển về trang Login để đăng nhập
                response.sendRedirect("login");
            } else {
                // Tài khoản đã tồn tại
                request.setAttribute("mess", "Tên đăng nhập này đã có người dùng!");
                request.getRequestDispatcher("register.jsp").forward(request, response);
            }
        }
    }
}