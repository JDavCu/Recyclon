package org.zabalburu.DAO;

import java.util.List; //Dependencia del array, el array depende de ella.

import org.zabalburu.domain.Banco;

public interface BancoDAO {
    List<Banco> obtenerBancos();
    void eliminarBanco (Banco banco);
    void guardarBanco(Banco banco);
}

/*
    1. List
    Es una interfaz. Define qué operaciones podemos hacer con una lista, pero no cómo se almacenan los datos. (BancoDAO)
    2. ArrayList
    Es una clase que implementa List. Es decir, permite crear una lista y guardar elementos. (BancoDAOMemoria)
*/