package vn.quynhon.phongtro.controller;


import vn.quynhon.phongtro.dao.RoomDao;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/delete-room")
public class DeleteRoomServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // 1. Lấy ID phòng cần xóa từ URL
        String id = request.getParameter("id");
        
        // 2. Gọi DAO để xóa
        RoomDao dao = new RoomDao();
        // Ép kiểu String về int
        dao.deleteRoom(Integer.parseInt(id));
        
        // 3. Xóa xong thì quay về trang quản lý để xem danh sách mới
        response.sendRedirect("manage-room");
    }
}