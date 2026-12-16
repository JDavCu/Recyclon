package org.zabalburu.DAO;

import java.util.List;

import org.zabalburu.domain.Pagos;
import org.zabalburu.domain.Ventas;

public interface VentasDAO {
    void añadirVenta(Ventas venta);
    Ventas buscarPorIdVentas(String idVentas);
    List <Ventas> listarVentas();
    boolean actualizarVentas(Ventas ventas);


}
