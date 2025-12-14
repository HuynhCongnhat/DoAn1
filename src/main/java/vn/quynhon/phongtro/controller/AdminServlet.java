package vn.quynhon.phongtro.controller;


import vn.quynhon.phongtro.dao.UserDao;
import vn.quynhon.phongtro.model.User;
import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/admin")
public class AdminServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // 1. Kiểm tra quyền Admin
        HttpSession session = request.getSession();
        User acc = (User) session.getAttribute("account");
        
        // Nếu chưa đăng nhập hoặc không phải ADMIN -> Đuổi về
        if (acc == null || !acc.getRole().equals("ADMIN")) {
            response.sendRedirect("login");
            return;
        }

        // 2. Lấy danh sách User
        UserDao dao = new UserDao();
        List<User> list = dao.getAllUsers();
        
        request.setAttribute("listU", list);
        request.getRequestDispatcher("admin.jsp").forward(request, response);
    }
}