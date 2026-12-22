package org.zabalburu.DAO;

import java.util.ArrayList;
import java.util.List;

import org.zabalburu.domain.Mueble;

public class MuebleDAOMemoria implements MuebleDAO {
    private final List<Mueble> muebles = new ArrayList<>();

    @Override 
    public void anadirMueble(Mueble mueble) {
        this.muebles.add(mueble);
    }

    @Override 
    public Mueble buscarPorIDmueble(String idMueble) {
        for (Mueble mueble : muebles) {
            if (mueble.getIdMueble().equals(idMueble)) {
                return mueble;
            }
        }
        return null;
    }

    @Override
    public List<Mueble> ListarMuebles() {
        return new ArrayList<>(this.muebles);
    }

    @Override 
    public boolean actualizarMuebles(Mueble mueble) {
        for (int i = 0; i < muebles.size(); i++) {
            if (muebles.get(i).getIdMueble().equals(mueble.getIdMueble())) {
                muebles.set(i, mueble);
                return true;
            }
        }
        return false;
    }

    @Override 
    public boolean eliminarMueble(String idMueble) {
        for (int i = 0; i < muebles.size(); i++) {
            if (muebles.get(i).getIdMueble().equals(idMueble)) {
                muebles.remove(i);
                return true;
            }
        }
        return false;
    }

    @Override
    public double precioMueble(String idMueble) {
        Mueble mueble = buscarPorIDmueble(idMueble);
        return mueble.getPrecioAdquisicion();
    }

    @Override
    public double precioConIva(String idMueble, double iva) {
        double precioMueble = precioMueble(idMueble);
        return precioMueble * (1 + iva);
    }

}
