package org.zabalburu.DAO;

import java.util.ArrayList;
import java.util.List;
import org.zabalburu.domain.Banco;
import java.time.LocalDateTime;

public interface BancoDAO {
    List<Banco> obtenerBancos();
    void eliminarBanco (Banco banco);
    void guardarBanco(Banco banco);
}
