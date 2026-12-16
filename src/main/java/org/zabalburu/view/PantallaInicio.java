package org.zabalburu.view;

import java.util.List;
import java.util.Scanner;

import org.zabalburu.Controlador.Controlador;
import org.zabalburu.domain.CuentasTrabajadores;
import org.zabalburu.ichueca.terminalUtils.utils.TerminalANSI;
import org.zabalburu.ichueca.terminalUtils.utils.VisorImagenes;
import org.zabalburu.view.PantallaLectura;


public class PantallaInicio {

        private final Controlador controlador;
        private final VisorImagenes visor;
        private final Scanner scanner;
        private final PantallaLectura pantallaLectura;
        private String usuario;
        private String contrasena;
        private final PantallaCarga pantallaCarga;

        public PantallaInicio(Scanner scanner, PantallaLectura pantallaLectura, Controlador controlador, PantallaCarga pantallaCarga) {

                this.pantallaCarga = pantallaCarga;
                this.controlador = controlador;
                this.visor = new VisorImagenes();
                visor.establecerTamaño(18, 8);
                visor.alinearIzquierda();
                this.scanner = scanner;
                this.pantallaLectura = pantallaLectura;
        }

        public void inicioTrabajador(PantallaVerificacion pantallaVerificacion) {

                System.out.println(
                                TerminalANSI.RESET +
                                                TerminalANSI.CLEAR_SCREEN +
                                                TerminalANSI.GO_HOME);
                escribir(
                                6,
                                50,
                                TerminalANSI.BOLD + TerminalANSI.CYAN + "Nuevo Cliente" + TerminalANSI.RESET);

                escribir(
                                9,
                                45,
                                TerminalANSI.BOLD + TerminalANSI.CYAN + "Usuario" + TerminalANSI.RESET);

                escribir(
                                13,
                                45,
                                TerminalANSI.BOLD + TerminalANSI.CYAN + "Contraseña" + TerminalANSI.RESET);

                escribir(5, 15, "");
                System.out.flush();
                visor.establecerTamaño(30, 15);
                visor.mostrar("imagenespro/cliente.png");

                escribir(
                                10,
                                44,
                                TerminalANSI.CYAN +
                                                "┌" + "─".repeat(20) + "┐" +
                                                TerminalANSI.RESET);
                for (int fila = 11; fila < 12; fila++) {
                        escribir(
                                        fila,
                                        44,
                                        TerminalANSI.CYAN +
                                                        "│" +
                                                        TerminalANSI.RESET);

                        escribir(
                                        fila,
                                        65,
                                        TerminalANSI.CYAN +
                                                        "│" +
                                                        TerminalANSI.RESET);
                }
                escribir(
                                12,
                                44,
                                TerminalANSI.CYAN +
                                                "└" + "─".repeat(20) + "┘" +
                                                TerminalANSI.RESET);
                /*
                 * Cuadro de texto para la contraseña.
                 */
                escribir(
                                14,
                                44,
                                TerminalANSI.CYAN +
                                                "┌" + "─".repeat(20) + "┐" +
                                                TerminalANSI.RESET);
                for (int fila = 15; fila < 16; fila++) {
                        escribir(
                                        fila,
                                        44,
                                        TerminalANSI.CYAN +
                                                        "│" +
                                                        TerminalANSI.RESET);

                        escribir(
                                        fila,
                                        65,
                                        TerminalANSI.CYAN +
                                                        "│" +
                                                        TerminalANSI.RESET);
                }
                escribir(
                                16,
                                44,
                                TerminalANSI.CYAN +
                                                "└" + "─".repeat(20) + "┘" +
                                                TerminalANSI.RESET);
                dibujarMarco();

                usuario = pantallaLectura.leerTexto(11, 45);
                contrasena = pantallaLectura.leerTexto(15, 45);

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
                                                "┌" + "─".repeat(86) + "┐" +
                                                TerminalANSI.RESET);
                for (int fila = 4; fila < 24; fila++) {
                        escribir(
                                        fila,
                                        3,
                                        TerminalANSI.CYAN +
                                                        "│" +
                                                        TerminalANSI.RESET);
                        escribir(
                                        fila,
                                        90,
                                        TerminalANSI.CYAN +
                                                        "│" +
                                                        TerminalANSI.RESET);
                }
                escribir(
                                24,
                                3,
                                TerminalANSI.CYAN +
                                                "└" + "─".repeat(86) + "┘" +
                                                TerminalANSI.RESET);
        }

        

}