/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kelas;

import java.awt.HeadlessException;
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
public class product2 extends koneksi2{
    private String productName, productDescription;
    private int productId, productCategory, productPrice;
    private final Connection koneksi2;
    private PreparedStatement ps;
    private Statement st;
    private ResultSet rs;
    private String query;
    
    public product2(){
        koneksi2 = super.configDB();
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getProductDescription() {
        return productDescription;
    }

    public void setProductDescription(String productDescription) {
        this.productDescription = productDescription;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public int getProductCategory() {
        return productCategory;
    }

    public void setProductCategory(int productCategory) {
        this.productCategory = productCategory;
    }

    public int getProductPrice() {
        return productPrice;
    }

    public void setProductPrice(int productPrice) {
        this.productPrice = productPrice;
    }
    
    public void TambahProduct(){
        query = "INSERT INTO product VALUES(?,?,?,?,?)";
        
        try {
            ps = koneksi2.prepareStatement(query);
            ps.setInt(1, productId);
            ps.setString(2, productName);
            ps.setInt(3, productCategory);
            ps.setString(4, productDescription);
            ps.setInt(5, productPrice);
            ps.executeUpdate();
            ps.close();
            JOptionPane.showMessageDialog(null, "Data berhasil ditambahkan");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Data gagal ditambahkan");
        }
    } 
    
    public void UbahProduct(){
        query = "UPDATE product SET produkName=?, produkCategory=?, produkDescription=?, "
                + "produkPrice=? WHERE produkId=?";
        
        try {
            ps = koneksi2.prepareStatement(query);
            ps.setString(1, productName);
            ps.setInt(2, productCategory);
            ps.setString(3, productDescription);
            ps.setInt(4, productPrice);
            ps.setInt(5, productId);
            
            ps.executeUpdate();
            ps.close();
            JOptionPane.showMessageDialog(null, "Data berhasil diubah");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Data gagal diubah");
        }
    }
    
    public void HapusProduct(){
        query = "DELETE FROM product WHERE produkId = ? ";
        
        try {
            ps = koneksi2.prepareStatement(query);
            ps.setInt(1, productId);
            ps.executeUpdate();
            ps.close();
            JOptionPane.showMessageDialog(null, "Data berhasil dihapus");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "data gagal dihapus");
        }
    }
    
    public ResultSet TampilProduct(){
        query = "SELECT * FROM product";

        try {
            st = koneksi2.createStatement();
            rs = st.executeQuery(query);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Data gagal ditampilkan");
            System.out.println("Error: " + e.getMessage());
        }
        return rs;
    }
    

}
