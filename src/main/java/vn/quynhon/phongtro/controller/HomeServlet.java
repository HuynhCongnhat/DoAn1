package vn.quynhon.phongtro.controller;

import vn.quynhon.phongtro.dao.RoomDao;
import vn.quynhon.phongtro.model.Room;
import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

// Khi người dùng vào trang chủ (đường dẫn /) thì Servlet này sẽ chạy
@WebServlet(urlPatterns = {"/home", ""}) 
public class HomeServlet extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // 1. Gọi DAO lấy danh sách phòng
        RoomDao dao = new RoomDao();
        List<Room> list = dao.getAllRooms();
        
        // 2. Đẩy dữ liệu sang JSP
        request.setAttribute("listRoom", list);
        
        // 3. Chuyển hướng về trang index.jsp để hiển thị
        request.getRequestDispatcher("index.jsp").forward(request, response);
    }
}