package org.example.model;

import org.example.connection.ConexionBBDD;

import java.sql.SQLException;
import java.util.Objects;

public class Producto {

    Integer id;
    String referencia;
    String nombre;
    Double precio;
    Integer stock;

    public Producto() {
    }

    public Producto(Integer id) {
        this.id = id;
    }

    public Producto(String referencia, String nombre, Double precio, Integer stock) {
        this.id = null;
        this.referencia = referencia;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    public Producto(Integer id, String referencia, String nombre, Double precio, Integer stock) {
        this.id = id;
        this.referencia = referencia;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getReferencia() {
        return referencia;
    }

    public void setReferencia(String referencia) {
        this.referencia = referencia;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Producto producto = (Producto) o;
        return Objects.equals(id, producto.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "Producto{" +
                "id=" + id +
                ", referencia='" + referencia + '\'' +
                ", nombre='" + nombre + '\'' +
                ", precio=" + precio +
                ", stock=" + stock +
                '}';
    }

}
