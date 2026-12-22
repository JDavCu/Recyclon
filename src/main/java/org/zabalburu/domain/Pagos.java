package org.zabalburu.domain;

import java.time.LocalDate;

public class Pagos {
    private String idPagos;
    private String tipoP;
    private LocalDate fechaPago;
    private double cantidadP;
    private Proveedor proveedor;
    private final Banco banco;
   
  

    public Pagos(String idPagos, String tipoP, LocalDate fechaPago, double cantidadP, Proveedor proveedor, Banco banco) {
        this.idPagos = idPagos;
        this.tipoP = tipoP;
        this.fechaPago = fechaPago;
        this.cantidadP = cantidadP;
        this.proveedor = proveedor;
        this.banco = banco;
    }

    public String getIdPagos() {
        return idPagos;
    }

    public Banco getBanco() {
        return banco;
    }

    public Proveedor getProveedor() {
        return proveedor;
    }

    public void setIdPagos(String idPagos) {
        this.idPagos = idPagos;
    }

    public String getTipo() {
        return tipoP;
    }

    public void setTipo(String tipo) {
        this.tipoP = tipo;
    }

    public LocalDate getFechaPago() {
        return fechaPago;
    }

    public void setFechaPago(LocalDate fechaPago) {
        this.fechaPago = fechaPago;
    }

    public double getCantidad() {
        return cantidadP;
    }

    public void setCantidad(double cantidad) {
        this.cantidadP = cantidad;
    }

    @Override
    public String toString() {
        return "Ventas [idPagos=" + idPagos + ", tipo=" + tipoP + 
        ", fechaPago=" + fechaPago + ", cantidad=" + cantidadP
                + "]";
    }

}
