package org.zabalburu.view;

import java.util.Scanner;
import org.zabalburu.ichueca.terminalUtils.utils.TerminalANSI;
import org.zabalburu.ichueca.terminalUtils.utils.VisorImagenes;
import org.zabalburu.view.PantallaLectura;

public class PantallaInicio {

        private final VisorImagenes visor;
        private final Scanner scanner;
        private final PantallaLectura pantallaLectura;

        public PantallaInicio(Scanner scanner, PantallaLectura pantallaLectura) {

                this.visor = new VisorImagenes();
                visor.establecerTamaño(18, 8);
                visor.alinearIzquierda();
                this.scanner = scanner;
                this.pantallaLectura = pantallaLectura;
        }

        public void inicioTrabajador() {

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

                pantallaLectura.leerTexto(11, 45);
                pantallaLectura.leerPassword(15, 45);

                System.out.print(TerminalANSI.goTo(26, 1));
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

        public static void main(String[] args) {
                PantallaInicio vc = new PantallaInicio(new Scanner(System.in),
                                new PantallaLectura(new Scanner(System.in)));
                vc.inicioTrabajador();

        }
}