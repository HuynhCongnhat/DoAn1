package vn.quynhon.phongtro.dao;

import vn.quynhon.phongtro.config.DBConnection;
import vn.quynhon.phongtro.model.Room;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class RoomDao {
    // Hàm lấy tất cả các phòng đang 'AVAILABLE'
    public List<Room> getAllRooms() {
        List<Room> list = new ArrayList<>();
        String query = "SELECT * FROM rooms WHERE status = 'AVAILABLE'";
        
        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                list.add(new Room(
                    rs.getInt("id"),
                    rs.getString("title"),
                    rs.getString("description"),
                    rs.getDouble("price"),
                    rs.getDouble("area"),
                    rs.getString("address"),
                    rs.getString("image_url") // Chú ý: Tên cột trong DB là image_url
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
    
    // 2. Tìm kiếm phòng theo từ khóa (Tên hoặc Địa chỉ)
    public List<Room> searchRooms(String keyword) {
        List<Room> list = new ArrayList<>();
        // Dùng LIKE %...% để tìm kiếm gần đúng
        String query = "SELECT * FROM rooms WHERE status = 'AVAILABLE' AND (title LIKE ? OR address LIKE ?)";
        
        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(query);
            // Thêm dấu % vào đầu và cuối từ khóa
            String searchStr = "%" + keyword + "%"; 
            ps.setString(1, searchStr);
            ps.setString(2, searchStr);
            
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Room(
                    rs.getInt("id"),
                    rs.getString("title"),
                    rs.getString("description"),
                    rs.getDouble("price"),
                    rs.getDouble("area"),
                    rs.getString("address"),
                    rs.getString("image_url")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // 3. Lấy chi tiết 1 phòng theo ID
    public Room getRoomById(String id) {
        String query = "SELECT * FROM rooms WHERE id = ?";
        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, id);
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                return new Room(
                    rs.getInt("id"),
                    rs.getString("title"),
                    rs.getString("description"),
                    rs.getDouble("price"),
                    rs.getDouble("area"),
                    rs.getString("address"),
                    rs.getString("image_url")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null; // Không tìm thấy phòng
    }

    // 4. Lấy danh sách phòng của một chủ trọ cụ thể
    public List<Room> getRoomsByLandlord(int landlordId) {
        List<Room> list = new ArrayList<>();
        String query = "SELECT * FROM rooms WHERE landlord_id = ?";
        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, landlordId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Room(
                    rs.getInt("id"),
                    rs.getString("title"),
                    rs.getString("description"),
                    rs.getDouble("price"),
                    rs.getDouble("area"),
                    rs.getString("address"),
                    rs.getString("image_url")
                ));
            }
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }

    // 5. Thêm phòng mới
    public void insertRoom(int landlordId, String title, String desc, double price, double area, String address, String image) {
        String query = "INSERT INTO rooms (landlord_id, title, description, price, area, address, image_url, status) VALUES (?,?,?,?,?,?,?, 'AVAILABLE')";
        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, landlordId);
            ps.setString(2, title);
            ps.setString(3, desc);
            ps.setDouble(4, price);
            ps.setDouble(5, area);
            ps.setString(6, address);
            ps.setString(7, image);
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }

    // 6. Cập nhật thông tin phòng
    public void updateRoom(int id, String title, String desc, double price, double area, String address, String image) {
        String query = "UPDATE rooms SET title=?, description=?, price=?, area=?, address=?, image_url=? WHERE id=?";
        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, title);
            ps.setString(2, desc);
            ps.setDouble(3, price);
            ps.setDouble(4, area);
            ps.setString(5, address);
            ps.setString(6, image);
            ps.setInt(7, id);
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }

    // 7. Xóa phòng theo ID
    public void deleteRoom(int id) {
        String query = "DELETE FROM rooms WHERE id = ?";
        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}