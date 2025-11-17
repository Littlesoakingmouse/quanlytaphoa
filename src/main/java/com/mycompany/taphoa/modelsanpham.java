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
public class modelsanpham {
    private String url = "jdbc:mysql://localhost:3306/tap_hoa_db";
    private String user = "root";
    private String password = "5505";
    
    

    public void addSanPham(SanPhamEntity sanPham) {
        String sql = "INSERT INTO SanPham (name, price, stockQuantity, description, idTheSanPham) VALUES (?, ?, ?, ?, ?)";
        
        try (Connection conn = DriverManager.getConnection(url, user, password);
            PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, sanPham.getName());
            pstmt.setBigDecimal(2, sanPham.getPrice());
            pstmt.setInt(3, sanPham.getStockQuantity());
            pstmt.setString(4, sanPham.getDescription());
            pstmt.setInt(5, sanPham.getIdTheSanPham());
            
            int rowsAffected = pstmt.executeUpdate();  
            System.out.println(rowsAffected + " 'sản phẩm' added.");
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Chức năng 2: Cập nhật sản phẩm
     */

    public void updateSanPham(SanPhamEntity sanPham) {
        String sql = "UPDATE SanPham SET name = ?, price = ?, stockQuantity = ?, description = ?, idTheSanPham = ? WHERE id = ?";
        
        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, sanPham.getName());
            pstmt.setBigDecimal(2, sanPham.getPrice());
            pstmt.setInt(3, sanPham.getStockQuantity());
            pstmt.setString(4, sanPham.getDescription());
            pstmt.setInt(5, sanPham.getIdTheSanPham());
            pstmt.setInt(6, sanPham.getId()); // id cho vế WHERE
            
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("SanPham with ID " + sanPham.getId() + " was updated successfully.");
            } else {
                System.out.println("No SanPham found with ID " + sanPham.getId() + ". Nothing was updated.");
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Chức năng 5: Xóa sản phẩm
     */

    public void deleteSanPham(int id) {
        String sql = "DELETE FROM SanPham WHERE id = ?";
        
        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);

            int rowsAffected = pstmt.executeUpdate();
            System.out.println(rowsAffected + " 'sản phẩm' deleted.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Chức năng 4: Hiển thị toàn bộ sản phẩm
     */

    public List<SanPhamEntity> getAllSanPham() {
        String sql = "SELECT * FROM SanPham";
        List<SanPhamEntity> listSanPham = new ArrayList<>();
        SanPhamEntity sp = null; // Giữ style của bạn
        
        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement pstmt = conn.prepareStatement(sql)) { 
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while(rs.next()) {
                    sp = new SanPhamEntity(); // Tạo mới
                    sp.setId(rs.getInt("id"));
                    sp.setName(rs.getString("name"));
                    sp.setPrice(rs.getBigDecimal("price"));
                    sp.setStockQuantity(rs.getInt("stockQuantity"));
                    sp.setDescription(rs.getString("description"));
                    sp.setIdTheSanPham(rs.getInt("idTheSanPham"));
                    
                    listSanPham.add(sp);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return listSanPham;
    }

    /**
     * Chức năng 3: Tìm kiếm sản phẩm theo tên
     */

    public List<SanPhamEntity> searchSanPhamByName(String name) {
        String sql = "SELECT * FROM SanPham WHERE name LIKE ?";
        List<SanPhamEntity> listSanPham = new ArrayList<>();
        SanPhamEntity sp = null;
        
        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {  
            
            pstmt.setString(1, "%" + name + "%"); // Thêm % để tìm kiếm gần đúng
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while(rs.next()) {
                    sp = new SanPhamEntity();
                    sp.setId(rs.getInt("id"));
                    sp.setName(rs.getString("name"));
                    sp.setPrice(rs.getBigDecimal("price"));
                    sp.setStockQuantity(rs.getInt("stockQuantity"));
                    sp.setDescription(rs.getString("description"));
                    sp.setIdTheSanPham(rs.getInt("idTheSanPham"));
                    
                    listSanPham.add(sp);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return listSanPham;
    }

    /**
     * Chức năng Bổ sung: Lấy sản phẩm theo ID
     */

    public SanPhamEntity getSanPhamById(int id) {
        String sql = "SELECT * FROM SanPham WHERE id = ?";
        SanPhamEntity sp = null;
        
        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {  
            
            pstmt.setInt(1, id);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if(rs.next()) { // Chỉ tìm 1
                    sp = new SanPhamEntity();
                    sp.setId(rs.getInt("id"));
                    sp.setName(rs.getString("name"));
                    sp.setPrice(rs.getBigDecimal("price"));
                    sp.setStockQuantity(rs.getInt("stockQuantity"));
                    sp.setDescription(rs.getString("description"));
                    sp.setIdTheSanPham(rs.getInt("idTheSanPham"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return sp; // Trả về null nếu không tìm thấy
    }
}
