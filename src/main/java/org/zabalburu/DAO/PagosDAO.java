package org.zabalburu.DAO;

import java.util.List;

import org.zabalburu.domain.Pagos;

public interface PagosDAO {
    void añadirPago(Pagos pago);
    Pagos buscarPorIdPagos(String idPagos);
    List <Pagos> listarPagos();
    boolean actualizarPagos(Pagos pago);



}
