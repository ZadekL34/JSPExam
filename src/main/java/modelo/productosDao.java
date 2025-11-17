/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import conexion.conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author kevin
 */
public class productosDao {
    public void insertarProducto(String Idproducto, String Modelo, String Marca, String Serie,Double Precio){
        String SQL = "INSERT INTO Producto (Idproducto,Modelo,Marca,Serie,Precio) VALUES(?,?,?,?,?)";
       try(Connection con = conexion.conectar();
       PreparedStatement ps = con.prepareStatement(SQL)){
           ps.setString(1,Idproducto);
           ps.setString(2,Modelo);
           ps.setString(3,Marca);
           ps.setString(4,Serie);
           ps.setDouble(5,Precio);
           ps.executeUpdate();
         
       }catch(SQLException e){
       
       }
    }
    public List<Productos>obtenerProductos(){
    List<Productos> productos = new ArrayList<>();
    ResultSet rs=null;
    String SQL = "SELECT * FROM Producto";
       try(Connection con = conexion.conectar();
       PreparedStatement ps = con.prepareStatement(SQL)){
        rs = ps.executeQuery(); 
        while(rs.next()){
           Productos producto = new Productos();
           producto.setIdproducto(rs.getString("Idproducto"));
           producto.setModelo(rs.getString("Modelo"));
           producto.setMarca(rs.getString("Marca"));
           producto.setSerie(rs.getString("Serie"));
           producto.setPrecio(rs.getDouble("Precio"));
           productos.add(producto);
        }
       }catch(SQLException e){
        e.printStackTrace();
       }
       return productos;
    }
    public void modificarProducto(String Idproducto, String Modelo, String Marca, String Serie,Double Precio){
        String SQL = "UPDATE Producto Set Modelo = ?, Marca = ?, Serie = ?, Precio = ? WHERE Idproducto = ?;";
       try(Connection con = conexion.conectar();
       PreparedStatement ps = con.prepareStatement(SQL)){
           ps.setString(1,Idproducto);
           ps.setString(2,Modelo);
           ps.setString(3,Marca);
           ps.setString(4,Serie);
           ps.setDouble(5,Precio);
           ps.executeUpdate();
         
       }catch(SQLException e){
           e.printStackTrace();
       }
    }
    public void elimiarProducto(String Idproducto){
        String SQL = "DELETE FROM Producto WHERE Idproducto=?";
       try(Connection con = conexion.conectar();
       PreparedStatement ps = con.prepareStatement(SQL)){
           ps.setString(1,Idproducto);
           ps.executeUpdate();
         
       }catch(SQLException e){
           e.printStackTrace();
       }
    }
}
