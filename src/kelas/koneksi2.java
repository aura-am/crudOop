/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kelas;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
/**
 *
 * @author Hype G12
 */
public class koneksi2 {
    private Connection mysqlconfig;
    public Connection configDB(){
        try {
            String url="jdbc:mysql://localhost:3306/crudOop_202457201016"; //url database
            String user="root"; //user database
            String pass="";
            mysqlconfig=DriverManager.getConnection(url, user, pass);
        } catch (SQLException e) {
            System.out.println("Koneksi gagal: " + e.getMessage());
        }
        return mysqlconfig;
    }
}
