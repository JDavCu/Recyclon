package org.zabalburu.DAO;

import java.util.ArrayList;
import java.util.List;

import org.zabalburu.domain.Pagos;

public class PagosDAOMemoria implements PagosDAO {
    private final List<Pagos> pagos= new ArrayList<>();

    public void insetarPago(Pagos pago){
        pagos.add(pago);
    }

    public 

    @Override
    public void añadirPago(Pagos pago) {
        
        throw new UnsupportedOperationException("Unimplemented method 'añadirPago'");
    }

    @Override
    public Pagos buscarPorIdPagos(String idPagos) {
       
        throw new UnsupportedOperationException("Unimplemented method 'buscarPorIdPagos'");
    }

    @Override
    public List<Pagos> listarPagos() {
       
        throw new UnsupportedOperationException("Unimplemented method 'listarPagos'");
    }

    @Override
    public boolean actualizarPagos(Pagos pago) {
        
        throw new UnsupportedOperationException("Unimplemented method 'actualizarPagos'");
    }
    

}
