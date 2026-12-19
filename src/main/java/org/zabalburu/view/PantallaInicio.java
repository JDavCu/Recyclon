package org.zabalburu.view;

import java.time.temporal.Temporal;

import org.zabalburu.ichueca.terminalUtils.utils.TerminalANSI;
import org.zabalburu.ichueca.terminalUtils.utils.VisorImagenes;


public class PantallaInicio {

        
        
        private final VisorImagenes visor;
      
        private final PantallaLectura pantallaLectura;
        private String usuario;
        private String contrasena;
        private final PantallaCarga pantallaCarga;

        public PantallaInicio(PantallaLectura pantallaLectura,
                        PantallaCarga pantallaCarga) {
                
                this.pantallaCarga = pantallaCarga;
                this.visor = new VisorImagenes();
                visor.alinearIzquierda();
                visor.establecerTamaño(18, 8);

                
                this.pantallaLectura = pantallaLectura;
        }

        public void inicioTrabajador(PantallaVerificacion pantallaVerificacion) {

                System.out.println(
                                TerminalANSI.RESET +
                                                TerminalANSI.CLEAR_SCREEN +
                                                TerminalANSI.GO_HOME);
                escribir(
                                5,
                                37,
                                TerminalANSI.BOLD + TerminalANSI.CYAN + "◆  R E C Y C L O N  ◆" + TerminalANSI.RESET);

                escribir(
                                6,
                                28,
                                TerminalANSI.rgbText(156, 156, 156) + " Compra y venta de mobiliario de oficina"
                                                + TerminalANSI.RESET);

                escribir(
                                7,
                                29,
                                TerminalANSI.CYAN + "─────────────────  ◆  ───────────────── " + TerminalANSI.RESET);

                escribir(
                                9,
                                47,
                                TerminalANSI.WHITE + "Acceso de trabajadores" + TerminalANSI.RESET);

                escribir(
                                10,
                                47,
                                TerminalANSI.rgbText(156, 156, 156) + "Introduce tus credenciales"
                                                + TerminalANSI.RESET);

                /*
                 * Cuadro de para el Usuario
                 */

                escribir(
                                12,
                                48,
                                TerminalANSI.CYAN + "╭" + "─" + TerminalANSI.WHITE + TerminalANSI.BOLD + " Usuario "
                                                + TerminalANSI.CYAN + "─".repeat(26) + "╮"
                                                + TerminalANSI.RESET);
                for (int fila = 13; fila < 14; fila++) {
                        escribir(
                                        fila,
                                        48,
                                        TerminalANSI.CYAN + "│"
                                                        + TerminalANSI.RESET);

                        escribir(
                                        fila,
                                        85,
                                        TerminalANSI.CYAN + "│"
                                                        + TerminalANSI.RESET);
                }
                escribir(
                                14,
                                48,
                                TerminalANSI.CYAN + "╰" + "─".repeat(36) + "╯"
                                                + TerminalANSI.RESET);

                /*
                 * Cuadro de Contraseña.
                 */

                escribir(
                                16,
                                48,
                                TerminalANSI.CYAN + "╭" + "─" + TerminalANSI.WHITE + TerminalANSI.BOLD + " Contraseña "
                                                + TerminalANSI.CYAN + "─".repeat(23) + "╮"
                                                + TerminalANSI.RESET);
                for (int fila = 17; fila < 18; fila++) {
                        escribir(
                                        fila,
                                        48,
                                        TerminalANSI.CYAN + "│"
                                                        + TerminalANSI.RESET);

                        escribir(
                                        fila,
                                        85,
                                        TerminalANSI.CYAN + "│"
                                                        + TerminalANSI.RESET);
                }
                escribir(
                                18,
                                48,
                                TerminalANSI.CYAN + "╰" + "─".repeat(36) + "╯"
                                                + TerminalANSI.RESET);

                System.out.println(TerminalANSI.goTo(6, 10));

                System.out.flush();
                visor.establecerTamaño(45, 25);
                visor.mostrar("imagenespro/cliente.png");

                escribir(
                        28, 
                        5, 
                        TerminalANSI.rgbText(156, 156, 156) + "Recyclon · Panel de trabajo" 
                        + TerminalANSI.RESET);

                escribir(
                        28,
                        75,
                        TerminalANSI.rgbText(156, 156, 156) + "ENTER para Confirmar" 
                        + TerminalANSI.RESET );


                dibujarMarco();

                usuario = pantallaLectura.leerTexto(13, 49);
                contrasena = pantallaLectura.leerTexto(17, 49);

                System.out.println(
                                TerminalANSI.RESET +
                                                TerminalANSI.CLEAR_SCREEN +
                                                TerminalANSI.GO_HOME);

                pantallaCarga.mostrarCarga("Verificando Usuario y Contraseña", 2);
                pantallaVerificacion.verificacionUsuario(usuario, contrasena);

                System.out.print(TerminalANSI.goTo(27, 1));
                System.out.flush();

        }

        private void escribir(int fila, int columna, String texto) {
                System.out.println(
                                TerminalANSI.goTo(fila, columna) + texto);
        }

        private void dibujarMarco() {
                escribir(
                                3,
                                3,
                                TerminalANSI.CYAN +
                                                "╔" + "═".repeat(92) + "╗" +
                                                TerminalANSI.RESET);
                for (int fila = 4; fila < 30; fila++) {
                        escribir(
                                        fila,
                                        3,
                                        TerminalANSI.CYAN +
                                                        "║" +
                                                        TerminalANSI.RESET);
                }
                escribir(4, 96, TerminalANSI.CYAN +
                                "║      " +
                                TerminalANSI.RESET);
                escribir(5, 97, TerminalANSI.CYAN +
                                "║      " +
                                TerminalANSI.RESET);
                escribir(6, 96, TerminalANSI.CYAN +
                                "║      " +
                                TerminalANSI.RESET);
                escribir(7, 97, TerminalANSI.CYAN +
                                "║      " +
                                TerminalANSI.RESET);

                for (int fila = 8; fila < 30; fila++) {
                        escribir(
                                        fila,
                                        96,
                                        TerminalANSI.CYAN +
                                                        "║      " +
                                                        TerminalANSI.RESET);
                }
                escribir(
                                30,
                                3,
                                TerminalANSI.CYAN +
                                                "╚" + "═".repeat(92) + "╝" +
                                                TerminalANSI.RESET);

                escribir(26, 3, TerminalANSI.CYAN + "╟" + "─".repeat(92) + "╢" + TerminalANSI.RESET);
        }

}