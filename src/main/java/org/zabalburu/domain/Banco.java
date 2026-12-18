package org.zabalburu.domain;



public class Banco {
    // rosa campo
    private int IDBanco; //Aqui está vacio
    private String nombre;
    private String telefono;
    
    // rosa constructor, da un valor a los campos del objeto (Banco) ->
    public Banco (int IDBanco, String nombre, String telefono) {
        this.IDBanco = IDBanco; // rosa Esto define q el ID tenga un valor int, toma valor
        this.nombre = nombre;
        this.telefono = telefono;
    }

    public int getIDBanco() {
        return IDBanco;
    }

    public String getNombre() {
        return nombre;
    }

    public String getTelefono() {
        return telefono;
    }
    

    public void setIDBanco(int IDBanco) {
        this.IDBanco = IDBanco;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

   
    @Override
    public String toString() {//el toString es para que no me enseñe la dirección del objeto, sino para que me enseñe lo que yo le ande solicitando.
        return  "Información sobre su banco" +
                "ID de su banco: " + IDBanco +
                "Nombre: " + nombre +
                "Telefono: " + telefono;
    }
}
