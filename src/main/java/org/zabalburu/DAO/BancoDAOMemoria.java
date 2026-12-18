package org.zabalburu.DAO;

import java.util.ArrayList;
import java.util.List;

import org.zabalburu.domain.Banco;


public class BancoDAOMemoria implements BancoDAO {
    
    private final List <Banco> bancos = new ArrayList <>(); 
    
    @Override
    public void guardarBanco (Banco banco){
        bancos.add(banco);
    }

    @Override
    public List<Banco> obtenerBancos(){
        return bancos;
    }
    
    @Override
    public void eliminarBanco (Banco banco){
        bancos.remove(banco);
    }


}
