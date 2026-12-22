package org.zabalburu.DAO;

import java.util.List;

import org.zabalburu.domain.CuentasTrabajadores;

public interface CuentasTrabajadoresDAO {
    void añadircuenta(CuentasTrabajadores cuentasTrabajores);

    CuentasTrabajadores buscarPorUsuario(String usuario);

    /**
     * azul /cuentasTrabajadores necesita un metodo buscar contraseña para poder
     * azul /verificar el usuario al momento de incializar la aplicación.
     */
    CuentasTrabajadores buscarPorContraseña(String contraseña);

    List<CuentasTrabajadores> listarTodas();

}
