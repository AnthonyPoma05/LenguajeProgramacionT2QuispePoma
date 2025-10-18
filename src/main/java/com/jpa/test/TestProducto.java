package com.jpa.test;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import com.jpa.dao.CrudProducto;
import com.jpa.modelo.tbl_productoT2;

public class TestProducto {

    public static void main(String[] args) {
        CrudProducto crud = new CrudProducto();
        tbl_productoT2 prod = new tbl_productoT2();

        // Registrar Producto
        
        prod.setNombreT2("Azúcar Morena");
        prod.setPrecioT2(1.75);
        prod.setCantidadT2(120);
        prod.setNroLoteT2("AZU202504");
        prod.setDescripcionT2("Azúcar morena en bolsa 1kg");
        prod.setEstadoT2("Activo");
        
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        try {
            Date fechaVenc = sdf.parse("2026-12-31");
            Date fechaFab = sdf.parse("2024-01-01");
            prod.setFechaVencimT2(fechaVenc);
            prod.setFechaFabriT2(fechaFab);
        } catch (Exception e) {
            e.printStackTrace();
        }

        crud.registrarProducto(prod);
        System.out.println("Producto registrado correctamente.");
        

        // Eliminar producto 
        
       /* prod.setIdProductoT2(2);
        crud.eliminarProducto(prod);
        System.out.println("Producto eliminado correctamente.");*/
        

        // Listar productos
        List<tbl_productoT2> listaProductos = crud.listadoProducto();
        SimpleDateFormat sdfMostrar = new SimpleDateFormat("dd/MM/yyyy");

        for (tbl_productoT2 producto : listaProductos) {
            System.out.println("Nombre: " + producto.getNombreT2() +
                    ", Precio: " + producto.getPrecioT2() +
                    ", Cantidad: " + producto.getCantidadT2() +
                    ", Nro Lote: " + producto.getNroLoteT2() +
                    ", Descripción: " + producto.getDescripcionT2() +
                    ", Estado: " + producto.getEstadoT2() +
                    ", Fecha Vencimiento: " + (producto.getFechaVencimT2() != null ? sdfMostrar.format(producto.getFechaVencimT2()) : "N/A") +
                    ", Fecha Fabricación: " + (producto.getFechaFabriT2() != null ? sdfMostrar.format(producto.getFechaFabriT2()) : "N/A"));
        }
    }
}
