package org.zabalburu.DAO;

import java.util.List;

import java.util.ArrayList;

import org.zabalburu.domain.Pagos;
import org.zabalburu.domain.Proveedor;

public class ProveedoresDAOMemoria implements ProveedoresDAO{
    private final List<Proveedor> proveedores = new ArrayList<>();

  
 


   
   

    @Override
    public void insertar(Proveedor proveedor) {
        Proveedor.add(proveedor);
    }
    
    @Override
    public Proveedor buscarProveedor(int cdIdentificador) {
        for (Proveedor proveedor : proveedores) {
            if (proveedor.getCdIdentificador() == cdIdentificador) {
                return proveedor;
            }
        }
        return null;
    }

    @Override
    public List<Proveedor> listarTodas(){
        return new ArrayList<>();

    }

    @Override
    public boolean eliminarProveedor(int cdIdentificador) {
        Proveedor proveedor = buscarProveedor(cdIdentificador);

        if (proveedor != null) {
            Proveedor.remove(proveedor);
            return true;
        }

        return false;
    }



}
