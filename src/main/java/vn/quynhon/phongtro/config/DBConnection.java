package vn.quynhon.phongtro.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    // Cấu hình kết nối MySQL
    private static String dbURL = "jdbc:mysql://localhost:3306/quanlyphongtro?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    private static String user = "root";       
    private static String pass = "123456";     

    public static Connection getConnection() {
        Connection conn = null;
        try {
            // 1. Đăng ký Driver (bắt buộc với MySQL mới)
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // 2. Mở kết nối
            conn = DriverManager.getConnection(dbURL, user, pass);
            System.out.println("✅ Kết nối CSDL thành công!");
        } catch (ClassNotFoundException e) {
            System.out.println("❌ Không tìm thấy thư viện Driver MySQL!");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("❌ Kết nối thất bại! Kiểm tra lại tên DB, User hoặc Pass.");
            e.printStackTrace();
        }
        return conn;
    }

    // Hàm main này chỉ để chạy thử (Test) xem kết nối được chưa
    public static void main(String[] args) {
        getConnection();
    }
}
