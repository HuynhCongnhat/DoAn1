package vn.quynhon.phongtro.controller;

import vn.quynhon.phongtro.dao.RoomDao;
import vn.quynhon.phongtro.model.Room;
import vn.quynhon.phongtro.model.User;
import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/manage-room")
public class ManagerRoomServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // 1. Kiểm tra đăng nhập và quyền Chủ trọ
        HttpSession session = request.getSession();
        User acc = (User) session.getAttribute("account");
        
        if (acc == null || !acc.getRole().equals("LANDLORD")) {
            response.sendRedirect("login"); // Không phải chủ trọ thì đuổi về trang login
            return;
        }

        // 2. Lấy danh sách phòng của ông chủ này
        RoomDao dao = new RoomDao();
        List<Room> list = dao.getRoomsByLandlord(acc.getId());

        // 3. Đẩy sang trang JSP quản lý
        request.setAttribute("listP", list);
        request.getRequestDispatcher("manager-room.jsp").forward(request, response);
    }
}