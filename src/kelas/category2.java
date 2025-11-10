/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kelas;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.SQLException;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
/**
 *
 * @author Hype G12
 */


public class category2 extends koneksi2{
    private String categoryName;
    private int categoryId;
    private final Connection koneksi2;
    private PreparedStatement ps;
    private Statement st;
    private ResultSet rs;
    private String query;
    
public category2(){
    koneksi2 = super.configDB();
}

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public int getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }
    
    public void TambahCategory(){
        query = "INSERT INTO category (categoryName) VALUES(?)";
        
        try {
            ps = koneksi2.prepareStatement(query);
            ps.setString(1, categoryName);
            ps.executeUpdate();
            ps.close();
            JOptionPane.showMessageDialog(null, "Data berhasil ditambahkan");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Data gagal ditambahkan");
        }
    }
    
    public void UbahCategory(){
        query = "UPDATE category SET categoryName=? WHERE categoryId=?";
        
        try {
            ps = koneksi2.prepareStatement(query);
            ps.setString(1, categoryName);
            ps.setInt(2, categoryId);
            ps.executeUpdate();
            ps.close();
            
            JOptionPane.showMessageDialog(null, "Data berhasil diubah");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Data gagal diubah");
        }
    }
    
    public void HapusCategory(){
        query = "DELETE FROM category WHERE categoryId = ? ";
        
        try {
            ps = koneksi2.prepareStatement(query);
            ps.setInt(1, categoryId);
            ps.executeUpdate();
            ps.close();
            
            JOptionPane.showMessageDialog(null, "Data berhasil dihapus");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Data gagal dihapus");
        }
    }
    
    public ResultSet TampilCategory(){
        query = "SELECT * FROM category";
        
        try {
            st = koneksi2.createStatement();
            rs = st.executeQuery(query);   
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Data gagal ditampilkan : " + e.getMessage());
        }
        return rs;
    }
}
