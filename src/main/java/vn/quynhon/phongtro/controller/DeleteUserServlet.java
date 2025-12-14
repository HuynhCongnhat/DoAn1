package vn.quynhon.phongtro.controller;


import vn.quynhon.phongtro.dao.UserDao;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/delete-user")
public class DeleteUserServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String id = request.getParameter("id");
        UserDao dao = new UserDao();
        dao.deleteUser(Integer.parseInt(id));
        
        // Xóa xong quay lại trang admin
        response.sendRedirect("admin");
    }
}