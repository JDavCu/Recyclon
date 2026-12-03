package org.zabalburu.DAO;

import java.util.List;

import org.zabalburu.domine.Clientes;

public interface ClientesDAO {
    void anadirCliente(Clientes cliente);
    Clientes buscarPorIDCliente(String idcliente);
    List<Clientes> listarClientes();
    boolean actualizarCliente(Clientes cliente);
    boolean eliminarCliente(String idcliente);
}
