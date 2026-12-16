package org.zabalburu.controller;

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
import org.zabalburu.domain.CuentasTrabajadores;;

public class Controller {
    private final CuentasTrabajadoresDAO cuentasTrabajadoresDAO;
    private final ClientesDAO clienteDAO;
    private final MuebleDAO muebleDAO;
    private final ProveedoresDAO proveedorDAO;

    public Controller(ClientesDAO clienteDAO, MuebleDAO muebleDAO, ProveedoresDAO proveedorDAO) {
        this.clienteDAO = clienteDAO;
        this.muebleDAO = muebleDAO;
        this.proveedorDAO = proveedorDAO;
    }

    public boolean registrarcliente(int idcliente, String nombre, String apellidos,
            String dni_Nie, String correo, int telefono, String numeroDeCuenta) {
        if (nombre == null || nombre.isBlank() || apellidos == null || apellidos.isBlank() ||
                dni_Nie == null || dni_Nie.isBlank() || correo == null || correo.isBlank()) {
            return false;
        }
        if (clienteDAO.buscarPorIDCliente(idcliente) != null) {
            return false;
        }

        Clientes nuevo = new Clientes(idcliente, nombre, apellidos, dni_Nie, correo, telefono, numeroDeCuenta);
        clienteDAO.anadirCliente(nuevo);
        return true;

    }

    public boolean registrarMueble(String idMueble, String nombre, String marca, String modelo, String descripcion,
            String estado,
            double precioAdquisicion, LocalDate fechaAdquisicion) {

        if (nombre == null || nombre.isBlank() || marca == null || marca.isBlank() || modelo == null ||
                modelo.isBlank() || descripcion == null || descripcion.isBlank() || estado == null
                || estado.isBlank()) {
            return false;
        }
        if (muebleDAO.buscarPorIDmueble(idMueble) != null) {
            return false;
        }
        Mueble nuevo = new Mueble(idMueble, nombre, marca, modelo, descripcion, estado, precioAdquisicion,
                fechaAdquisicion);
        muebleDAO.anadirMueble(nuevo);
        return true;
    }

    public boolean registrarProveedor(String nombreEmpresa, String correo, int cdIdentificador, int telefono) {
        return false;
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
