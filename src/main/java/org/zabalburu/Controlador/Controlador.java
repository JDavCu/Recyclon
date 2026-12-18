package org.zabalburu.Controlador;

import java.util.List;

import org.zabalburu.DAO.BancoDAO;
import org.zabalburu.DAO.ClientesDAO;
import org.zabalburu.DAO.CuentasTrabajadoresDAO;
import org.zabalburu.DAO.MuebleDAO;
import org.zabalburu.DAO.ProveedoresDAO;
import org.zabalburu.domain.Banco;
import org.zabalburu.domain.Clientes;
import org.zabalburu.domain.CuentasTrabajadores;

public class Controlador {
    private final CuentasTrabajadoresDAO cuentasTrabajadoresDAO;
    private final ClientesDAO clienteDAO;
    private final MuebleDAO muebleDAO;
    private final ProveedoresDAO proveedorDAO;
    private final BancoDAO bancoDAO;
    
    public Controlador(CuentasTrabajadoresDAO cuentasTrabajadoresDAO, ClientesDAO clienteDAO, MuebleDAO muebleDAO,
            ProveedoresDAO proveedorDAO, BancoDAO bancoDAO) {
        this.cuentasTrabajadoresDAO = cuentasTrabajadoresDAO;
        this.clienteDAO = clienteDAO;
        this.muebleDAO = muebleDAO;
        this.proveedorDAO = proveedorDAO;
        this.bancoDAO = bancoDAO; //Declararlo dps de colocar el import y del campo.
    }

    /*
    * Bancos.
    */
    public List<Banco> obtenerBancos() {
        return bancoDAO.obtenerBancos();
    }

    // Colocamos return false primero si hubieramos colocado != en lo del IDBanco y lo del eliminar banco iria fuera, con el for.
    public boolean eliminarBanco(int IDBanco){
        for(Banco objetobanco : bancoDAO.obtenerBancos()){
            if(objetobanco.getIDBanco() == IDBanco){
                bancoDAO.eliminarBanco(objetobanco);
                return true;
            }
        } return false;
    }
    //int IDBanco, String nombre, String telefono, 
    public boolean guardarBanco(int IDBanco, String nombre, String telefono){
        for(Banco objetobanco : bancoDAO.obtenerBancos()){
            if(objetobanco.getIDBanco() == IDBanco){
                return false;
            }
            if(nombre == null || telefono == null){
                return false;
            }
        }   Banco nuevo = new Banco(IDBanco, nombre, telefono); //Para que me guarde un banco, tiene que crear uno primero.
            bancoDAO.guardarBanco(nuevo);
            return true;
        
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
