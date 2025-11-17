/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.taphoa;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author ADMIN
 */
public class modelthesanpham {
    private String url = "jdbc:mysql://localhost:3306/tap_hoa_db";
    private String user = "root";
    private String password = "5505"; // Lấy từ file EmployeeDaoImpl của bạn

    
    /**
     * Chức năng 6: Tạo mới thẻ sản phẩm
     */

    public void addTheSanPham(TheSanPhamEntity theSanPham) {
        // Tên bảng và cột phải khớp CSDL: TheSanPham (name, description)
        String sql = "INSERT INTO TheSanPham (name, description) VALUES (?, ?)";
        
        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, theSanPham.getName());
            pstmt.setString(2, theSanPham.getDescription());
            
            int rowsAffected = pstmt.executeUpdate();  
            System.out.println(rowsAffected + " 'thẻ sản phẩm' added.");
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Chức năng 7: Hiển thị toàn bộ thẻ sản phẩm
     */

    public List<TheSanPhamEntity> getAllTheSanPham() {
        String sql = "SELECT * FROM TheSanPham";
        List<TheSanPhamEntity> listTheSanPham = new ArrayList<>();
        TheSanPhamEntity theSP = null; // Giữ style của bạn
        
        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement pstmt = conn.prepareStatement(sql)) { 
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while(rs.next()) {
                    theSP = new TheSanPhamEntity(); // Tạo mới
                    theSP.setId(rs.getInt("id"));
                    theSP.setName(rs.getString("name"));
                    theSP.setDescription(rs.getString("description"));
                    
                    listTheSanPham.add(theSP);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return listTheSanPham;
    }

    /**
     * Chức năng Bổ sung: Cập nhật thẻ sản phẩm
     */

    public void updateTheSanPham(TheSanPhamEntity theSanPham) {
        String sql = "UPDATE TheSanPham SET name = ?, description = ? WHERE id = ?";
        
        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, theSanPham.getName());
            pstmt.setString(2, theSanPham.getDescription());
            pstmt.setInt(3, theSanPham.getId()); // id cho vế WHERE
            
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("TheSanPham with ID " + theSanPham.getId() + " was updated successfully.");
            } else {
                System.out.println("No TheSanPham found with ID " + theSanPham.getId() + ". Nothing was updated.");
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Chức năng Bổ sung: Xóa thẻ sản phẩm
     */

    public void deleteTheSanPham(int id) {
        String sql = "DELETE FROM TheSanPham WHERE id = ?";
        
        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);

            int rowsAffected = pstmt.executeUpdate();
            System.out.println(rowsAffected + " 'thẻ sản phẩm' deleted.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Chức năng Bổ sung: Lấy thẻ sản phẩm theo ID
     */

    public TheSanPhamEntity getTheSanPhamById(int id) {
        String sql = "SELECT * FROM TheSanPham WHERE id = ?";
        TheSanPhamEntity theSP = null;
        
        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {  
            
            pstmt.setInt(1, id);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if(rs.next()) { // Chỉ tìm 1
                    theSP = new TheSanPhamEntity();
                    theSP.setId(rs.getInt("id"));
                    theSP.setName(rs.getString("name"));
                    theSP.setDescription(rs.getString("description"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return theSP; // Trả về null nếu không tìm thấy
    }
}
