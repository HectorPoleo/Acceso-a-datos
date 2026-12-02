package org.example.model;

import org.example.connection.ConexionBBDD;

import java.sql.SQLException;
import java.util.Objects;

public class Pedido {

    Integer id;
    Integer idProducto;
    String cliente;
    Integer cantidad;
    Double total;
    String observaciones;

    public Pedido() {
    }

    public Pedido(Integer id) {
        this.id = id;
    }

    public Pedido(Integer idProducto, String cliente, Integer cantidad, Double total, String observaciones) {
        this.id = null;
        this.idProducto = idProducto;
        this.cliente = cliente;
        this.cantidad = cantidad;
        this.total = total;
        this.observaciones = observaciones;
    }

    public Pedido(Integer id, Integer idProducto, String cliente, Integer cantidad, Double total, String observaciones) {
        this.id = id;
        this.idProducto = idProducto;
        this.cliente = cliente;
        this.cantidad = cantidad;
        this.total = total;
        this.observaciones = observaciones;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(Integer idProducto) {
        this.idProducto = idProducto;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public Double getTotal() {
        return total;
    }

    public void setTotal(Double total) {
        this.total = total;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Pedido pedido = (Pedido) o;
        return Objects.equals(id, pedido.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "Pedido{" +
                "id=" + id +
                ", idProducto=" + idProducto +
                ", cliente='" + cliente + '\'' +
                ", cantidad=" + cantidad +
                ", total=" + total +
                ", observaciones='" + observaciones + '\'' +
                '}';
    }
}
