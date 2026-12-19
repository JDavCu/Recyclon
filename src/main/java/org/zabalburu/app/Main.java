package org.zabalburu.app;
import java.util.Scanner;

import org.zabalburu.Controlador.Controlador;
import org.zabalburu.DAO.BancoDAO;
import org.zabalburu.DAO.BancoDAOMemoria;
import org.zabalburu.DAO.ClientesDAO;
import org.zabalburu.DAO.ClientesDAOMemoria;
import org.zabalburu.DAO.CuentasTrabajadoresDAO;
import org.zabalburu.DAO.CuentasTrabajadoresDAOMemoria;
import org.zabalburu.DAO.MuebleDAO;
import org.zabalburu.DAO.MuebleDAOMemoria;
import org.zabalburu.DAO.ProveedoresDAO;
import org.zabalburu.DAO.ProveedoresDAOMemoria;
import org.zabalburu.ichueca.terminalUtils.utils.Alineacion;
import org.zabalburu.view.PantallaCarga;
import org.zabalburu.view.PantallaInicio;
import org.zabalburu.view.PantallaLectura;
import org.zabalburu.view.PantallaVerificacion;


public class Main {
    public static void main(String[] args) throws Exception {

        CuentasTrabajadoresDAO cuentasTrabajadoresDAO = new CuentasTrabajadoresDAOMemoria();
        ClientesDAO clientesDAO = new ClientesDAOMemoria();
        MuebleDAO muebleDAO = new MuebleDAOMemoria();
        ProveedoresDAO proveedoresDAO = new ProveedoresDAOMemoria();
        BancoDAO bancoDAO = new BancoDAOMemoria();

        Controlador ct = new Controlador(cuentasTrabajadoresDAO, clientesDAO, muebleDAO, proveedoresDAO, bancoDAO);

        PantallaLectura pl = new PantallaLectura(new Scanner(System.in));

        PantallaCarga pc = new PantallaCarga();

        PantallaInicio pt = new PantallaInicio(pl, pc);

        PantallaVerificacion pv = new PantallaVerificacion(ct);

        
        datosDeEjemplo(ct);
        pt.inicioTrabajador(pv);
    }
        private static void datosDeEjemplo(Controlador controlador){ 
            //es un método
            controlador.registrarCuenta("Unax", "1234");
            controlador.registrarCuenta("Flavio", "juanito alcachofa");
        }

        
}

    
