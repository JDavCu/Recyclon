package org.zabalburu.DAO;

import java.util.List;

import org.zabalburu.domain.Clientes;

public interface ClientesDAO {
    void anadirCliente(Clientes cliente);
    List<Clientes> listarClientes();
    boolean actualizarCliente(Clientes cliente);
    boolean eliminarCliente(String idcliente);
    Clientes buscarPorDni_Nie (String dni_Nie);

}
