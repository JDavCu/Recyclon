package org.zabalburu.domain;

public class Clientes {
    
    private String dni_Nie;
    private String nombre;
    private String apellidos;
    private String correo;
    private int telefono;

    public Clientes(String dni_Nie, String nombre, String apellidos, String correo, int telefono) {
        this.dni_Nie = dni_Nie;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.correo = correo;
        this.telefono = telefono;
 
    }


    
    public String getDni_Nie() {
        return dni_Nie;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public String getCorreo() {
        return correo;
    }

    public int getTelefono() {
        return telefono;
    }

    public void setDni_Nie(String dni_Nie) {
        this.dni_Nie = dni_Nie;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public void setTelefono(int telefono) {
        this.telefono = telefono;
    }

    @Override
    public String toString() {
        return "Información del cliente: " +
                "DNI/NIE: " + dni_Nie +
                ", Nombre: " + nombre +
                ", Apellidos: " + apellidos +
                ", Correo: " + correo +
                ", Teléfono: " + telefono;
    }   
}