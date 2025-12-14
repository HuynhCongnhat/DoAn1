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

@WebServlet("/search")
public class SearchServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // 1. Lấy từ khóa người dùng nhập (phải xử lý UTF-8 để tìm tiếng Việt)
        request.setCharacterEncoding("UTF-8");
        String txt = request.getParameter("keyword"); // name="keyword" bên JSP
        
        // 2. Gọi DAO tìm kiếm
        RoomDao dao = new RoomDao();
        List<Room> list = dao.searchRooms(txt);
        
        // 3. Đẩy list kết quả về lại trang index.jsp
        // Lưu ý: Đặt tên biến là "listRoom" để khớp với vòng lặp <c:forEach> ở index.jsp
        request.setAttribute("listRoom", list);
        
        // Giữ lại từ khóa ở ô tìm kiếm để người dùng biết mình vừa tìm gì
        request.setAttribute("lastSearch", txt);
        
        request.getRequestDispatcher("index.jsp").forward(request, response);
    }
}