package org.zabalburu.DAO;

import java.util.ArrayList;
import org.zabalburu.domain.Banco;


public class BancoDAOMemoria implements BancoDAO {
    
    private ArrayList <Banco> bancos = new ArrayList <>(); 
    
    @Override
    public void guardarBanco (Banco banco){
        bancos.add(banco);
    }

    @Override
    public ArrayList <Banco> obtenerBancos(){
        return bancos;
    }
    
    @Override
    public void eliminarBanco (Banco banco){
        bancos.remove(banco);
    }


}
