package org.example.repository;

import org.example.connection.ConexionBBDD;
import org.example.model.Pedido;

import java.sql.*;

public class PedidoRepository {
    private final Connection cn;
    private static final String PATHSCRIPT = "setup_almacen.sql";

    public PedidoRepository()throws SQLException {
        cn = ConexionBBDD.getConnection();
    }

    public boolean insertarPedido(Pedido pedido){
        try (PreparedStatement pt = cn.prepareStatement("INSERT INTO pedidos(idProducto, cliente, cantidad, total, observaciones) VALUES (?,?,?,?,?)", Statement.RETURN_GENERATED_KEYS)){
            pt.setInt(1, pedido.getIdProducto());
            pt.setString(2, pedido.getCliente());
            pt.setInt(3, pedido.getCantidad());
            pt.setDouble(4, pedido.getTotal());
            pt.setString(5, pedido.getObservaciones());
            pt.executeUpdate();
            try (ResultSet rs = pt.getGeneratedKeys()){
                if(rs.next()){
                    pedido.setId(rs.getInt(1));
                }
            }
            System.out.println("Se inserta con exito: "+ pedido+ "con id: "+pedido.getId());
            return true;
        }catch (SQLException e){
            System.out.println(e.getMessage());
            return false;
        }
    }

    public Pedido findById(Integer id){
        try (PreparedStatement pt = cn.prepareStatement("SELECT * FROM pedidos WHERE id = ?")){
            pt.setInt(1, id);
            ResultSet rs = pt.executeQuery();
            if (rs.next()){
                Integer idProducto = rs.getInt("idProducto");
                String cliente = rs.getString("cliente");
                Integer cantidad = rs.getInt("cantidad");
                Double total = rs.getDouble("total");
                String observaciones = rs.getString("observaciones");
                System.out.println(new Pedido(idProducto,cliente, cantidad, total, observaciones));
                return new Pedido(idProducto,cliente, cantidad, total, observaciones);
            }
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
        return null;
    }
}
