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

@WebServlet("/change-password")
public class ChangePasswordServlet extends HttpServlet {

    // 1. Hiện Form đổi mật khẩu
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Kiểm tra nếu chưa đăng nhập thì đá về trang login
        HttpSession session = request.getSession();
        if (session.getAttribute("account") == null) {
            response.sendRedirect("login");
            return;
        }
        request.getRequestDispatcher("change-password.jsp").forward(request, response);
    }

    // 2. Xử lý logic đổi mật khẩu
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Lấy thông tin user đang đăng nhập từ Session
        HttpSession session = request.getSession();
        User acc = (User) session.getAttribute("account");

        // Nếu session hết hạn hoặc chưa đăng nhập
        if (acc == null) {
            response.sendRedirect("login");
            return;
        }

        String oldPass = request.getParameter("oldPass");
        String newPass = request.getParameter("newPass");
        String confirmPass = request.getParameter("confirmPass");

        // Validate
        if (!oldPass.equals(acc.getPassword())) {
            // Mật khẩu cũ không đúng
            request.setAttribute("mess", "Mật khẩu cũ không chính xác!");
            request.getRequestDispatcher("change-password.jsp").forward(request, response);
        } else if (!newPass.equals(confirmPass)) {
            // Xác nhận mật khẩu không khớp
            request.setAttribute("mess", "Mật khẩu xác nhận không khớp!");
            request.getRequestDispatcher("change-password.jsp").forward(request, response);
        } else {
            // Tất cả đều đúng -> Gọi DAO update
            UserDao dao = new UserDao();
            dao.changePassword(acc.getId(), newPass);
            
            // Cập nhật lại mật khẩu mới vào Session (để không cần đăng nhập lại)
            acc.setPassword(newPass);
            session.setAttribute("account", acc);

            // Thông báo thành công
            request.setAttribute("success", "Đổi mật khẩu thành công!");
            request.getRequestDispatcher("change-password.jsp").forward(request, response);
        }
    }
}