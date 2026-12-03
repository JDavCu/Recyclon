package org.zabalburu.DAO;


import java.util.ArrayList;
import java.util.List;

import org.zabalburu.domain.Proveedor;

public interface ProveedoresDAO {
    

        void insertar (Proveedor proveedor);

        Proveedor buscarPorId(int id);

        List<Proveedor> listarTodas();
    

}