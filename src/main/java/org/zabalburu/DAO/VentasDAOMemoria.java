package org.zabalburu.DAO;

import java.util.ArrayList;
import java.util.List;

import org.zabalburu.domain.Clientes;
import org.zabalburu.domain.Pagos;
import org.zabalburu.domain.Ventas;

public class VentasDAOMemoria implements VentasDAO {
    private final List<Ventas> ventas= new ArrayList<>();

    @Override
    public void añadirVenta(Ventas venta) {
        ventas.add(venta);

     

    }

    @Override
    public Ventas buscarPorIdVentas(String idVentas) {
       for(Ventas venta : ventas){
        if(venta.getIdVentas().equals(idVentas)){
            return venta;
        }
     
       }
       return null;
    }

    @Override
    public List<Ventas> listarVentas() {
      return new ArrayList<>(this.ventas);
    }

    @Override
    public boolean actualizarVentas(Ventas ventas) {
        for (int i = 0; i < this.ventas.size(); i++){
            if (this.ventas.get(i).getIdVentas().equals(ventas.getIdVentas())){
                this.ventas.set(i, ventas);   
                return true;
            }
        }
        return false;
    }

    

}
