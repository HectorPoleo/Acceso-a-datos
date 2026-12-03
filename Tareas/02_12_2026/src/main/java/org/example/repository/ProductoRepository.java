package org.example.repository;

import org.example.connection.ConexionBBDD;
import org.example.model.Producto;

import java.sql.*;

public class ProductoRepository {
    private static final String PATHSCRIPT = "setup_almacen.sql";


    public boolean insertarProducto(Connection cn, Producto producto){
        try (PreparedStatement pt = cn.prepareStatement("INSERT INTO productos(referencia, nombre, precio, stock) VALUES (?,?,?,?)", Statement.RETURN_GENERATED_KEYS)){
            pt.setString(1, producto.getReferencia());
            pt.setString(2, producto.getNombre());
            pt.setDouble(3, producto.getPrecio());
            pt.setInt(4, producto.getStock());
            pt.executeUpdate();
            try (ResultSet rs = pt.getGeneratedKeys()){
                if(rs.next()){
                    producto.setId(rs.getInt(1));
                }
            }
            System.out.println("Se inserta con exito: "+ producto);
            return true;
        }catch (SQLException e){
            System.out.println(e.getMessage());
            return false;
        }
    }

    public Producto findById(Connection cn, Integer id){
        try(PreparedStatement pt = cn.prepareStatement("SELECT * FROM productos WHERE id = ?")){
            pt.setInt(1,id);
            ResultSet rs = pt.executeQuery();
            if(rs.next()){
                String referencia = rs.getString("referencia");
                String nombre = rs.getString("nombre");
                Double precio = rs.getDouble("precio");
                Integer stock = rs.getInt("stock");
                System.out.println(new Producto(id ,referencia, nombre, precio, stock));
                return new Producto(id ,referencia, nombre, precio, stock);
            }
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
        return null;
    }

    public boolean deleteById(Connection cn, Integer id){
        try (PreparedStatement pt = cn.prepareStatement("DELETE FROM productos WHERE id = ?")){
            pt.setInt(1, id);
            return pt.executeUpdate() > 0;
        }catch (SQLException e){
            System.out.println(e.getMessage());
            return false;
        }
    }

    public boolean update(Connection cn, Producto producto){
        try(PreparedStatement pt = cn.prepareStatement("UPDATE productos SET referencia = ?, nombre = ?, precio = ?, stock = ? WHERE id = ?")){
            pt.setString(1, producto.getReferencia());
            pt.setString(2, producto.getNombre());
            pt.setDouble(3, producto.getPrecio());
            pt.setInt(4, producto.getStock());
            pt.setInt(5, producto.getId());
            return pt.executeUpdate() > 0;
        }catch (SQLException e){
            System.out.println(e.getMessage());
            return false;
        }
    }
}
