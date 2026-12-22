package org.zabalburu.view;

import org.zabalburu.Controlador.Controlador;
import org.zabalburu.ichueca.terminalUtils.utils.TerminalANSI;
import org.zabalburu.ichueca.terminalUtils.utils.VisorImagenes;

public class PantallaVerificacion {

    private final Controlador controlador;
    private final VisorImagenes visor;

    public PantallaVerificacion(Controlador controlador) {
        this.controlador = controlador;
        this.visor = new VisorImagenes();
        visor.establecerTamaño(18, 8);
        visor.alinearIzquierda();

    }

    private void escribir(int fila, int columna, String texto) {
        System.out.println(
                TerminalANSI.goTo(fila, columna) + texto);
    }

    public void verificacionUsuario(String usuario, String contrasena) {
        if (controlador.verificarLogin(usuario, contrasena)) {

            UsuarioCorrecto();
        } else {
            UsuarioIncorrecto();
        }
    }

    public void UsuarioIncorrecto() {

        System.out.println(
                TerminalANSI.RESET +
                        TerminalANSI.CLEAR_SCREEN +
                        TerminalANSI.GO_HOME);

        escribir(
                5,
                15,
                TerminalANSI.BOLD + TerminalANSI.CYAN + """
                                                        Usuario o contraseña incorrecta.
                                                                ㅤㅤㅤㅤㅤㅤㅤInténtelo denuevo.
                                                        """// NO CAMBIEN NADA DE ACÁ QUE SINO LUEGO NO SALE BIEN EN PANTALLA.
                        + TerminalANSI.RESET); 

        escribir(
                3,
                3,
                TerminalANSI.CYAN +
                        "┌" + "─".repeat(55) + "┐" +
                        TerminalANSI.RESET);
        for (int fila = 4; fila < 8; fila++) {
            escribir(
                    fila,
                    3,
                    TerminalANSI.CYAN +
                            "│" +
                            TerminalANSI.RESET);

            escribir(
                    fila,
                    59,
                    TerminalANSI.CYAN +
                            "│" +
                            TerminalANSI.RESET);
        }
        escribir(
                8,
                3,
                TerminalANSI.CYAN +
                        "└" + "─".repeat(55) + "┘" +
                        TerminalANSI.RESET);

        visor.establecerTamaño(7, 12);

        System.out.print(TerminalANSI.goTo(4, 5));
        System.out.flush();

        visor.mostrar("imagenespro/advertencia.png");

        System.out.println(TerminalANSI.goTo(10, 1));
        System.out.flush();
    }

    public void UsuarioCorrecto() {

        System.out.println(
                TerminalANSI.RESET +
                        TerminalANSI.CLEAR_SCREEN +
                        TerminalANSI.GO_HOME);

        escribir(5, 43, "R E C Y C L O N");

        escribir(7, 32, "Compra y venta de mobiliaria de oficina");

        escribir(11, 15, "Apartado: 1");
        escribir(15, 15, "Apartado: 2");
        escribir(19, 15, "Apartado: 3");
        escribir(11, 67, "Apartado: 4");
        escribir(15, 67, "Apartado: 5");
        escribir(19, 67, "Apartado: 6");
        
        marcoApartados(10, 14);
        marcoApartados(14, 14);
        marcoApartados(18, 14);
        marcoApartados(10, 66);
        marcoApartados(14, 66);
        marcoApartados(18, 66);
        escribir(3, 3, TerminalANSI.CYAN + "┌" + "─".repeat(96) + "┐" + TerminalANSI.RESET);
        for (int fila = 4; fila < 26; fila++) {
            escribir(fila, 3, TerminalANSI.CYAN + "│" + TerminalANSI.RESET);
            escribir(fila, 100, TerminalANSI.CYAN + "│" + TerminalANSI.RESET);
        }
        escribir(8, 4, TerminalANSI.CYAN + "─".repeat(96) + TerminalANSI.RESET);
        escribir(26, 3, TerminalANSI.CYAN + "└" + "─".repeat(96) + "┘" + TerminalANSI.RESET);
        
       

    }

    private void marcoApartados(int a, int b){
        escribir(a, b, TerminalANSI.CYAN + "┌" + "─".repeat(13) + "┐" + TerminalANSI.RESET);for (int fila = a + 1 ; fila < a + 2 ; fila++) {
            escribir(fila, b, TerminalANSI.CYAN + "│" + TerminalANSI.RESET);
            escribir(fila, b + 14, TerminalANSI.CYAN + "│" + TerminalANSI.RESET);
        }
        escribir(a + 2, b, TerminalANSI.CYAN + "└" + "─".repeat(13) + "┘" + TerminalANSI.RESET);
    }
}
