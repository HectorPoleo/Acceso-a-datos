package org.example.repository;

import org.example.connection.ConexionBBDD;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Scanner;

public class AppAlmacen {

    private final Connection cn;
    private static final String PATHSCRIPT = "setup_almacen.sql";

    public AppAlmacen() throws SQLException{
        cn = ConexionBBDD.getConnection();

    }

    public static void main(String[] args) {


    }

    public void configuracionMenu(){
        int eleccion;
        do {
            Scanner sc = new Scanner(System.in);
            eleccion = sc.nextInt();
            System.out.println("Que deseas hacer (Escribe un numero): " +
                    "\n 1ºInicializar / Restaurar BD desde script SQL" +
                    "\n 2ºAlta de nuevo producto(Clave autogenerada) " +
                    "\n 3ºConsultar, modificar o eliminar producto por id " +
                    "\n 4ºRegistrar nuevo pedido(Operacion Transaccional) " +
                    "\n 5ºHistorial de pedidos en orden inverso(Scrollable) " +
                    "\n 6ºConsultar pedido por posicion exacta(Scrollable) " +
                    "\n 7ºEstadisticas y tarifas(CallableStatement: Funciony Proc.) " +
                    "\n 8ºSalir");
            switch (eleccion){
                case 1:
                    ConexionBBDD.ejecutarScripts(cn, PATHSCRIPT);
            }
        }while (eleccion != 8);
    }

}
