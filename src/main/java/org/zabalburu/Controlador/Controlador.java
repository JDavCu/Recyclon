package org.zabalburu.Controlador;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import org.zabalburu.DAO.ClientesDAO;
import org.zabalburu.DAO.MuebleDAO;
import org.zabalburu.DAO.ProveedoresDAO;
import org.zabalburu.DAO.CuentasTrabajadoresDAO;
import org.zabalburu.domain.Clientes;
import org.zabalburu.domain.CuentasTrabajadores;
import org.zabalburu.domain.Mueble;
import org.zabalburu.domain.CuentasTrabajadores;

public class Controlador {
    private final CuentasTrabajadoresDAO cuentasTrabajadoresDAO;
    private final ClientesDAO clienteDAO;
    private final MuebleDAO muebleDAO;
    private final ProveedoresDAO proveedorDAO;
    
    public Controlador(CuentasTrabajadoresDAO cuentasTrabajadoresDAO, ClientesDAO clienteDAO, MuebleDAO muebleDAO,
            ProveedoresDAO proveedorDAO) {
        this.cuentasTrabajadoresDAO = cuentasTrabajadoresDAO;
        this.clienteDAO = clienteDAO;
        this.muebleDAO = muebleDAO;
        this.proveedorDAO = proveedorDAO;
    }
    
    /*
    * Clientes.
    */
    public boolean añadirCliente(String dni_Nie, String nombre, String apellidos, String correo, int telefono) {
        if (    dni_Nie == null   || dni_Nie.isEmpty()   ||
                nombre == null    || nombre.isEmpty()    ||
                apellidos == null || apellidos.isEmpty() ||
                correo == null    || correo.isEmpty()    ||
                telefono < 0) {
            return false;
        }
        if (clienteDAO.buscarPorDni_Nie(dni_Nie) != null){
            return false;
            
        }
        Clientes nuevoCliente = new Clientes(dni_Nie, nombre, apellidos, correo, telefono);
        clienteDAO.anadirCliente(nuevoCliente);
        return true;
    }

    public List<Clientes> listarClientes(){
        return clienteDAO.listarClientes();
    }

    public boolean actualizarCliente(){
        
        
        
        return true;
    }

    /*
    *  Cuentas Trabajadores.
    */

    public boolean registrarCuenta(String usuario, String contrasena) {
        // Si el nombre no existe --> no hacemos la operación
        if (usuario == null || usuario.isEmpty() ||
                contrasena == null || contrasena.isEmpty()) {
            return false;
        }
        // Si la categoría existe --> no hademos la operacion
        if (cuentasTrabajadoresDAO.buscarPorUsuario(usuario) != null) {
            return false;
        }

        CuentasTrabajadores nueva = new CuentasTrabajadores(usuario, contrasena);
        cuentasTrabajadoresDAO.añadircuenta(nueva);
        return true;
    }


    public List<CuentasTrabajadores> listarTrabajadores() {
        return cuentasTrabajadoresDAO.listarTodas();

    }

    public boolean verificarLogin(String usuario, String contrasena) {
        for (CuentasTrabajadores c : cuentasTrabajadoresDAO.listarTodas()) {
            if (c.getUsuario().equals(usuario) && c.getContraseña().equals(contrasena)) {
                return true;
            }
        }
        return false;
    }
}
