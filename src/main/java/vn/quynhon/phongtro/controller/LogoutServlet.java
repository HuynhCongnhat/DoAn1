package vn.quynhon.phongtro.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/logout")
public class LogoutServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // 1. Lấy phiên làm việc hiện tại
        HttpSession session = request.getSession();
        
        // 2. Xóa tài khoản khỏi session
        //session.removeAttribute("account");

        // 2. HỦY TOÀN BỘ SESSION (Thay vì chỉ xóa account)
        // Lệnh này tương đương với bước "Destroy" trong sơ đồ tuần tự
        session.invalidate();
        
        // 3. Quay về trang chủ
        response.sendRedirect("home");
    }
}