package vn.quynhon.phongtro.controller;

import vn.quynhon.phongtro.dao.RoomDao;
import vn.quynhon.phongtro.model.Room;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.UUID;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;

@WebServlet("/update-room")
@MultipartConfig(fileSizeThreshold = 1024 * 1024 * 2, // 2MB
                 maxFileSize = 1024 * 1024 * 10,      // 10MB
                 maxRequestSize = 1024 * 1024 * 50)   // 50MB
public class UpdateRoomServlet extends HttpServlet {

    // 1. GET: Lấy thông tin phòng cũ đổ lên Form để người dùng sửa
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String id = request.getParameter("id");
        RoomDao dao = new RoomDao();
        Room r = dao.getRoomById(id);
        
        request.setAttribute("room", r);
        request.getRequestDispatcher("update-room.jsp").forward(request, response);
    }

    // 2. POST: Nhận dữ liệu mới và Lưu vào Database
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        
        // Lấy ID (được giấu trong thẻ input hidden)
        String idStr = request.getParameter("id");
        int id = Integer.parseInt(idStr);
        
        String title = request.getParameter("title");
        String price = request.getParameter("price");
        String area = request.getParameter("area");
        String address = request.getParameter("address");
        String description = request.getParameter("description");

        // Lấy ảnh hiện tại từ database
        RoomDao dao = new RoomDao();
        Room currentRoom = dao.getRoomById(String.valueOf(id));
        String imagePath = (currentRoom != null && currentRoom.getImage() != null) 
                          ? currentRoom.getImage() 
                          : "assets/images/room1.jpg";

        // Xử lý upload ảnh mới (nếu có)
        try {
            Part filePart = request.getPart("imageFile");
            if (filePart != null && filePart.getSize() > 0) {
                String fileName = filePart.getSubmittedFileName();
                if (fileName != null && !fileName.isEmpty()) {
                    // Lấy extension của file
                    String extension = "";
                    int lastDot = fileName.lastIndexOf('.');
                    if (lastDot > 0) {
                        extension = fileName.substring(lastDot);
                    }
                    
                    // Tạo tên file unique để tránh trùng lặp
                    String uniqueFileName = UUID.randomUUID().toString() + extension;
                    
                    // Đường dẫn thư mục lưu ảnh (trong webapp)
                    String uploadPath = getServletContext().getRealPath("/") + "assets" + File.separator + "images";
                    File uploadDir = new File(uploadPath);
                    if (!uploadDir.exists()) {
                        uploadDir.mkdirs();
                    }
                    
                    // Lưu file
                    File file = new File(uploadDir, uniqueFileName);
                    Files.copy(filePart.getInputStream(), file.toPath(), StandardCopyOption.REPLACE_EXISTING);
                    
                    // Lưu đường dẫn tương đối để lưu vào database
                    imagePath = "assets/images/" + uniqueFileName;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            // Nếu upload lỗi, giữ nguyên ảnh cũ
        }

        dao.updateRoom(id, title, description, 
                       Double.parseDouble(price), Double.parseDouble(area), 
                       address, imagePath);
        
        // Cập nhật xong thì quay về trang quản lý
        response.sendRedirect("manage-room");
    }
}