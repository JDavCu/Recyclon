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
    public Clientes buscarPorIDCliente(String idcliente) {
        for (Clientes cliente : this.clientes) {
            if (cliente.getIDcliente() == Integer.parseInt(idcliente)) {
                return cliente;
            }
        }
        return null;
    }

    @Override
    public List<Clientes> listarClientes(){
        return new ArrayList<>(this.clientes);

    }
    @Override
    public boolean actualizarCliente(Clientes cliente){
        for (int i = 0; i < clientes.size(); i++){
            if (clientes.get(i).getIDcliente() == cliente.getIDcliente()){
                clientes.set(i, cliente);
                return true;
            }
        }
        return false;
    }

    
    @Override
    public boolean eliminarCliente(String idcliente){
        for (int i = 0; i < clientes.size(); i++){
            if (clientes.get(i).getIDcliente() == Integer.parseInt(idcliente)){
                clientes.remove(i);
                return true;
            }
        }
        return false;
    }
    

}
