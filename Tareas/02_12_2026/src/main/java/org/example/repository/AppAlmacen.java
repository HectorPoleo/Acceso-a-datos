package org.example.repository;

import org.example.connection.ConexionBBDD;
import org.example.model.Producto;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Scanner;

public class AppAlmacen {

    private final Connection cn;

    public AppAlmacen() throws SQLException{
        cn = ConexionBBDD.getConnection();
    }

    public static void main(String[] args) throws SQLException {
        AppAlmacen confg = new AppAlmacen();
        confg.configuracionMenu();

    }

    public void configuracionMenu(){
        int eleccion;
        int modulo;
        int eleccionId;
        ProductoRepository pr = new ProductoRepository();
            do {
                Scanner sc = new Scanner(System.in);
                System.out.println("Que deseas hacer (Escribe un numero): " +
                        "\n 1ºInicializar / Restaurar BD desde script SQL" +
                        "\n 2ºAlta de nuevo producto(Clave autogenerada) " +
                        "\n 3ºConsultar, modificar o eliminar producto por id " +
                        "\n 4ºRegistrar nuevo pedido(Operacion Transaccional) " +
                        "\n 5ºHistorial de pedidos en orden inverso(Scrollable) " +
                        "\n 6ºConsultar pedido por posicion exacta(Scrollable) " +
                        "\n 7ºEstadisticas y tarifas(CallableStatement: Funciony Proc.) " +
                        "\n 8ºSalir");
                eleccion = sc.nextInt();
                switch (eleccion) {
                    case 1:
                        ConexionBBDD.ejecutarScripts(cn);
                        break;
                    case 2:
                        pr.insertarProducto(cn ,new Producto("MA012","Carcasa", 100.0, 15));
                        break;
                    case 3:
                        do {
                            System.out.println("Que modulo deseas utilizar:" +
                                    "\n 1ºConsultar" +
                                    "\n 2ºModificar" +
                                    "\n 3ºEliminar" +
                                    "\n 4ºSalir");
                            modulo = sc.nextInt();
                            switch (modulo){
                                case 1:
                                    System.out.println("Indica el id del producto: ");
                                    eleccionId = sc.nextInt();
                                    pr.findById(cn, eleccionId);
                                    break;
                                case 2:
                                    System.out.println("Cual es el id del producto: ");
                                    Integer id = sc.nextInt();
                                    System.out.println("Cual es la referencia: ");
                                    String referencia = sc.next();
                                    System.out.println("Cual es el nombre del producto: ");
                                    String nombre = sc.next();
                                    System.out.println("Cual es el precio: ");
                                    Double precio = sc.nextDouble();
                                    System.out.println("Cual es el stock del producto: ");
                                    Integer stock = sc.nextInt();
                                    pr.update(cn, new Producto(id, referencia, nombre, precio, stock));
                                    break;
                            }
                        }while (modulo != 4);
                }
            } while (eleccion != 8);
    }

}
