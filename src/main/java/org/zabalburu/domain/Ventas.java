package org.zabalburu.domain;

import java.time.LocalDate;

public class Ventas {
     private String idVentas;
    private String tipoV;
    private LocalDate fechaVenta;
    private double cantidadV;
    private Clientes clientes;
  
  

   

    public Ventas(String idVentas, String tipoV, LocalDate fechaVenta, double cantidadV, Clientes clientes) {
        this.idVentas = idVentas;
        this.tipoV = tipoV;
        this.fechaVenta = fechaVenta;
        this.cantidadV = cantidadV;
        this.clientes = clientes;
    }

    public String getIdVentas() {
        return idVentas;
    }

    public void setIdVentas(String idVentas) {
        this.idVentas = idVentas;
    }

    public String getTipoV() {
        return tipoV;
    }

      

    public void setTipoV(String tipoV) {
        this.tipoV = tipoV;
    }

    public LocalDate getFechaVenta() {
        return fechaVenta;
    }

    public void setFechaVenta(LocalDate fechaVenta) {
        this.fechaVenta = fechaVenta;
    }

    public double getCantidadV() {
        return cantidadV;
    }

    public void setCantidadV(double cantidadV) {
        this.cantidadV = cantidadV;
    }

        public Clientes getClientes() {
        return clientes;
    }

    @Override
    public String toString() {
        return "Ventas [idVentas=" + idVentas + ", tipoV=" + tipoV + 
        ", fechaVenta=" + fechaVenta + ", cantidadV="
                + cantidadV + "]";
    }




}
