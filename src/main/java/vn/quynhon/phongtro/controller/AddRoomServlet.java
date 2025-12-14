package vn.quynhon.phongtro.controller;

import vn.quynhon.phongtro.dao.RoomDao;
import vn.quynhon.phongtro.model.User;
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
import javax.servlet.http.HttpSession;
import javax.servlet.http.Part;

@WebServlet("/add-room")
@MultipartConfig(fileSizeThreshold = 1024 * 1024 * 2, // 2MB
                 maxFileSize = 1024 * 1024 * 10,      // 10MB
                 maxRequestSize = 1024 * 1024 * 50)   // 50MB
public class AddRoomServlet extends HttpServlet {

    // 1. GET: Hiện form nhập liệu
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("room-form.jsp").forward(request, response);
    }

    // 2. POST: Nhận dữ liệu và Lưu vào DB
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8"); // Xử lý tiếng Việt

        // Lấy thông tin người đăng (Chủ trọ)
        HttpSession session = request.getSession();
        User acc = (User) session.getAttribute("account");
        
        // Lấy dữ liệu từ Form
        String title = request.getParameter("title");
        String price = request.getParameter("price");
        String area = request.getParameter("area");
        String address = request.getParameter("address");
        String description = request.getParameter("description");

        // Xử lý upload ảnh
        String imagePath = "assets/images/room1.jpg"; // Ảnh mặc định
        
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
            // Nếu upload lỗi, dùng ảnh mặc định
            imagePath = "assets/images/room1.jpg";
        }

        // Gọi DAO lưu lại
        RoomDao dao = new RoomDao();
        dao.insertRoom(acc.getId(), title, description, 
                       Double.parseDouble(price), Double.parseDouble(area), 
                       address, imagePath);
        
        // Lưu xong thì quay về trang quản lý
        response.sendRedirect("manage-room");
    }
}