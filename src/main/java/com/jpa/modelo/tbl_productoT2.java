package com.jpa.modelo;

import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

@Entity
@Table(name = "tbl_productot2")
public class tbl_productoT2 {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idProductoT2;

    private String nombreT2;
    private double precioT2;
    private double cantidadT2;
    private String nroLoteT2;
    private String descripcionT2;
    private String estadoT2;

    @Temporal(TemporalType.DATE)
    private Date fechaVencimT2;

    @Temporal(TemporalType.DATE)
    private Date fechaFabriT2;

    // Constructor vacío
    public tbl_productoT2() {
    }

    // Constructor con parámetros
    public tbl_productoT2(int idProductoT2, String nombreT2, double precioT2, double cantidadT2, String nroLoteT2,
                          String descripcionT2, String estadoT2, Date fechaVencimT2, Date fechaFabriT2) {
        this.idProductoT2 = idProductoT2;
        this.nombreT2 = nombreT2;
        this.precioT2 = precioT2;
        this.cantidadT2 = cantidadT2;
        this.nroLoteT2 = nroLoteT2;
        this.descripcionT2 = descripcionT2;
        this.estadoT2 = estadoT2;
        this.fechaVencimT2 = fechaVencimT2;
        this.fechaFabriT2 = fechaFabriT2;
    }

    // Getters y Setters
    public int getIdProductoT2() {
        return idProductoT2;
    }

    public void setIdProductoT2(int idProductoT2) {
        this.idProductoT2 = idProductoT2;
    }

    public String getNombreT2() {
        return nombreT2;
    }

    public void setNombreT2(String nombreT2) {
        this.nombreT2 = nombreT2;
    }

    public double getPrecioT2() {
        return precioT2;
    }

    public void setPrecioT2(double precioT2) {
        this.precioT2 = precioT2;
    }

    public double getCantidadT2() {
        return cantidadT2;
    }

    public void setCantidadT2(double cantidadT2) {
        this.cantidadT2 = cantidadT2;
    }

    public String getNroLoteT2() {
        return nroLoteT2;
    }

    public void setNroLoteT2(String nroLoteT2) {
        this.nroLoteT2 = nroLoteT2;
    }

    public String getDescripcionT2() {
        return descripcionT2;
    }

    public void setDescripcionT2(String descripcionT2) {
        this.descripcionT2 = descripcionT2;
    }

    public String getEstadoT2() {
        return estadoT2;
    }

    public void setEstadoT2(String estadoT2) {
        this.estadoT2 = estadoT2;
    }

    public Date getFechaVencimT2() {
        return fechaVencimT2;
    }

    public void setFechaVencimT2(Date fechaVencimT2) {
        this.fechaVencimT2 = fechaVencimT2;
    }

    public Date getFechaFabriT2() {
        return fechaFabriT2;
    }

    public void setFechaFabriT2(Date fechaFabriT2) {
        this.fechaFabriT2 = fechaFabriT2;
    }
}
