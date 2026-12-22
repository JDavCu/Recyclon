package org.zabalburu.DAO;

import java.util.List;

import org.zabalburu.domain.Mueble;

public interface MuebleDAO{

    void anadirMueble(Mueble mueble);
    Mueble buscarPorIDmueble(String idMueble);
    List<Mueble> ListarMuebles();
    boolean actualizarMuebles(Mueble mueble);
    boolean eliminarMueble(String idMueble);
    double precioMueble(String idMueble);
    double precioConIva(String idMueble, double iva);

}
