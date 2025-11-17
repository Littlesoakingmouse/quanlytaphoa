/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.taphoa;
import javax.swing.JFrame;

/**
 *
 * @author ADMIN
 */


// File chính sẽ chạy khi khởi động ứng dụng

public class Taphoa {

    public static void main(String[] args) {
        menuForm form = new menuForm(); // mở Form Menu chính
        form.setVisible(true);
        form.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
