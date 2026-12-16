package org.zabalburu.domain;

public class CuentasTrabajadores {
    private final String usuario;
    private final String contraseña;

    public CuentasTrabajadores(String usuario, String contraseña){
        this.usuario = usuario;
        this.contraseña = contraseña;

    }

    public String getUsuario() {
        return usuario;
    }

    public String getContraseña() {
        return contraseña;
    }

    @Override
    public String toString() {
        return "CuentasTrabajadores [usuario=" + usuario + ", contraseña=" + contraseña + "]";
    }
    

    
}
