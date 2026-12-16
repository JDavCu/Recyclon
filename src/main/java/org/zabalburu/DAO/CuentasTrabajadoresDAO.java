package org.zabalburu.DAO;


import java.util.List;

import org.zabalburu.domain.CuentasTrabajadores;

public interface CuentasTrabajadoresDAO {
    void añadircuenta(CuentasTrabajadores cuentasTrabajores);
    CuentasTrabajadores buscarPorUsuario(String usuario);
    CuentasTrabajadores buscarPorContraseña(String contraseña);
    List<CuentasTrabajadores> listarTodas();

}
