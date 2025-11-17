/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.taphoa;
import java.math.BigDecimal;
/**
 *
 * @author ADMIN
 */


class TheSanPhamEntity {

    private int id;
    private String name;
    private String description;

    // Constructor rỗng
    public TheSanPhamEntity() {
    }

    // Constructor đầy đủ
    public TheSanPhamEntity(int id, String name, String description) {
        this.id = id;
        this.name = name;
        this.description = description;
    }
    
    // Constructor để tạo mới (id tự động)
    public TheSanPhamEntity(String name, String description) {
        this.name = name;
        this.description = description;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        // Thường dùng để hiển thị trong JComboBox hoặc JList
        return this.name; 
    }
    
    
}    
    
class SanPhamEntity {

    private int id;
    private String name;
    private BigDecimal price; // Dùng BigDecimal cho tiền tệ
    private int stockQuantity;
    private String description;
    
    // THUỘC TÍNH MỚI ĐƯỢC THÊM VÀO:
    // Đây là khóa ngoại, liên kết đến id của TheSanPhamEntity
    private int idTheSanPham; 

    // Constructors
    public SanPhamEntity() {
    }

    
    // Constructor đầy đủ (ĐÃ CẬP NHẬT)
    public SanPhamEntity (int id, String name, BigDecimal price, int stockQuantity, String description, int idTheSanPham) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.stockQuantity = stockQuantity;
        this.description = description;
        this.idTheSanPham = idTheSanPham; // Thêm vào
    }
    
    // Constructor để tạo mới (ĐÃ CẬP NHẬT)
    public SanPhamEntity (String name, BigDecimal price, int stockQuantity, String description, int idTheSanPham) {
        this.name = name;
        this.price = price;
        this.stockQuantity = stockQuantity;
        this.description = description;
        this.idTheSanPham = idTheSanPham; // Thêm vào
    }

    // Getters and Setters (tất cả thuộc tính)
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    public void setStockQuantity(int stockQuantity) {
        this.stockQuantity = stockQuantity;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
    
    // Getter và Setter cho thuộc tính mới
    public int getIdTheSanPham() {
        return idTheSanPham;
    }

    public void setIdTheSanPham(int idTheSanPham) {
        this.idTheSanPham = idTheSanPham;
    }
    

    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", price=" + price +
                ", stockQuantity=" + stockQuantity +
                ", idTheSanPham=" + idTheSanPham + // Thêm vào
                '}';
    }
}

public class Entity {
    

}
