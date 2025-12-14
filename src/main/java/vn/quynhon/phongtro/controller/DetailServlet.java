package vn.quynhon.phongtro.controller;

import vn.quynhon.phongtro.dao.RoomDao;
import vn.quynhon.phongtro.model.Room;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/detail")
public class DetailServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // 1. Lấy ID từ đường dẫn
        String id = request.getParameter("id");
        
        // 2. Gọi DAO lấy thông tin chi tiết
        RoomDao dao = new RoomDao();
        Room r = dao.getRoomById(id);
        
        // 3. Đẩy dữ liệu sang JSP
        request.setAttribute("detail", r);
        
        // Chuyển hướng đến trang giao diện chi tiết
        request.getRequestDispatcher("room-detail.jsp").forward(request, response);
    }
}