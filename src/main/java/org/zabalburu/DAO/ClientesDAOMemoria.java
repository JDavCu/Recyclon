package org.zabalburu.DAO;

import java.util.ArrayList;
import java.util.List;

import org.zabalburu.domain.Clientes;

public class ClientesDAOMemoria implements ClientesDAO {
    private List<Clientes> clientes = new ArrayList<>();

    @Override
    public void anadirCliente(Clientes cliente) {
        this.clientes.add(cliente);
    }

    @Override
    public List<Clientes> listarClientes() {
        return new ArrayList<>(this.clientes);

    }

    @Override
    public boolean actualizarCliente(Clientes cliente) {
        for (int i = 0; i < clientes.size(); i++) {
            if (clientes.get(i).getDni_Nie().equals(cliente.getDni_Nie())) {
                clientes.set(i, cliente);
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean eliminarCliente(String idcliente) {
        for (int i = 0; i < clientes.size(); i++) {
            if (clientes.get(i).getDni_Nie().equals(idcliente)) {
                clientes.remove(i);
                return true;
            }
        }
        return false;
    }

    @Override
    public Clientes buscarPorDni_Nie(String dni_Nie) {

        for (Clientes clientes : this.clientes) {
            if (clientes.getDni_Nie() == dni_Nie) {
                return clientes;
            }
        }
        return null;
    }
}
