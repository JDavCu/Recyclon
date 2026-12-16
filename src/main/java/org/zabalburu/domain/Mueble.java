package org.zabalburu.domain;
import java.time.LocalDate;


public class Mueble {
    private String idMueble;
    private String nombre;
    private String marca;
    private String modelo;
    private String descripcion;
    private String estado;
    private double precioAdquisicion;
    private LocalDate fechaAdquisicion;
    
    public Mueble(String idMueble, String nombre, String marca, String modelo, String descripcion, String estado,
            double precioAdquisicion, LocalDate fechaAdquisicion) {
        
        this.idMueble = idMueble;
        this.nombre = nombre;
        this.marca = marca;
        this.modelo = modelo;
        this.descripcion = descripcion;
        this.estado = estado;
        this.precioAdquisicion = precioAdquisicion;
        this.fechaAdquisicion = fechaAdquisicion;
    }

    public String getIdMueble() {
        return idMueble;
    }

    public void setIdMueble(String idMueble) {
        this.idMueble = idMueble;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public double getPrecioAdquisicion() {
        return precioAdquisicion;
    }

    public void setPrecioAdquisicion(double precioAdquisicion) {
        if(precioAdquisicion < 0) {
            throw new IllegalArgumentException("El precio de adquisición no puede ser negativo.");
        }else {
            this.precioAdquisicion = precioAdquisicion;
        }
    }

    public LocalDate getFechaAdquisicion() {
        return fechaAdquisicion;
    }

    public void setFechaAdquisicion(LocalDate fechaAdquisicion) {
        this.fechaAdquisicion = fechaAdquisicion;
    }

    @Override 
    public String toString() {
        return "Mueble [idMueble=" + idMueble + ", nombre=" + nombre + ", marca=" + marca + ", modelo=" + modelo
                + ", descripcion=" + descripcion + ", estado=" + estado + ", precioAdquisicion=" + precioAdquisicion
                + ", fechaAdquisicion=" + fechaAdquisicion + "]";
    }
}
