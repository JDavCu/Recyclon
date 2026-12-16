package org.zabalburu.DAO;

import java.util.ArrayList;
import java.util.List;

import org.zabalburu.domain.Pagos;

public class PagosDAOMemoria implements PagosDAO {
    private final List<Pagos> pagos= new ArrayList<>();

    
    

   

    @Override
    public void añadirPago(Pagos pago) {
        pagos.add(pago);
    }

    @Override
    public Pagos buscarPorIdPagos(String idPagos) {
        for(Pagos pago : pagos ){
            if(pago.getIdPagos().equals(idPagos)){
                return pago;
            }

            
        }
       return null;
       
    }

    @Override
    public List<Pagos> listarPagos() {
       return new ArrayList<>(this.pagos);
    }

    @Override
    public boolean actualizarPagos(Pagos pago) {
        for(int i =0; i< pagos.size();i++){
            if(this.pagos.get(i).getIdPagos().equals(pago.getIdPagos())){
                pagos.set(i, pago);
                return true;
            }
        }
        
       return false;
    }
    

}
