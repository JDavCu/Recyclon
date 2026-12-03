package org.zabalburu.DAO;

import java.util.List;

import java.util.ArrayList;

import org.zabalburu.domain.Proveedor;

public class ProveedoresDAOMemoria implements ProveedoresDAO{
    private final List<Proveedor> proveedores = new ArrayList<>();

    // Insertar un proveedor
    public void insertarProveedor(Proveedor proveedor) {
        Proveedor.add(proveedor);
    }

    // Buscar un proveedor por su identificador
    public Proveedor buscarProveedor(int cdIdentificador) {
        for (Proveedor proveedor : proveedores) {
            if (proveedor.getCdIdentificador() == cdIdentificador) {
                return proveedor;
            }
        }
        return null;
    }

    // Eliminar un proveedor
    public boolean eliminarProveedor(int cdIdentificador) {
        Proveedor proveedor = buscarProveedor(cdIdentificador);

        if (proveedor != null) {
            Proveedor.remove(proveedor);
            return true;
        }

        return false;
    }

    @Override
    public void insertar(Proveedor proveedor) {
       
        throw new UnsupportedOperationException("Unimplemented method 'insertar'");
    }

    @Override
    public Proveedor buscarPorId(int id) {
        
        throw new UnsupportedOperationException("Unimplemented method 'buscarPorId'");
    }

    @Override
    public List<Proveedor> listarTodas() {
        
        throw new UnsupportedOperationException("Unimplemented method 'listarTodas'");
    }

}
