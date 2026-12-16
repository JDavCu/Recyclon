package org.zabalburu.DAO;

import org.zabalburu.domain.CuentasTrabajadores;
import java.util.ArrayList;
import java.util.List;

public class CuentasTrabajadoresDAOMemoria implements CuentasTrabajadoresDAO {

    private final List<CuentasTrabajadores> cuentasTrabajadores = new ArrayList<>();

    @Override
    public void añadircuenta(CuentasTrabajadores cuentasTrabajores) {
        this.cuentasTrabajadores.add(cuentasTrabajores);

    }

    @Override
    public CuentasTrabajadores buscarPorUsuario(String usuario) {
        for (CuentasTrabajadores cuentasTrabajadores : this.cuentasTrabajadores) {
            if (cuentasTrabajadores.getUsuario() == usuario) {
                return cuentasTrabajadores;
            }
        }
        return null;
    }

    @Override
    public CuentasTrabajadores buscarPorContraseña(String contraseña) {
        for (CuentasTrabajadores cuentasTrabajadores : this.cuentasTrabajadores) {
            if (cuentasTrabajadores.getContraseña() == contraseña) {
                return cuentasTrabajadores;
            }
        }
        return null;
    }

    @Override
    public List<CuentasTrabajadores> listarTodas() {
         return new ArrayList<>(this.cuentasTrabajadores);  
    }

}
