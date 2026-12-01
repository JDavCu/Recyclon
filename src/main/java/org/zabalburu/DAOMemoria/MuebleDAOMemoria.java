package org.zabalburu.DAOMemoria;

import java.util.ArrayList;
import java.util.List;

import org.zabalburu.domine.Mueble;

public class MuebleDAOMemoria implements org.zabalburu.DAO.MuebleDAO {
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

}
