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
                                14,
                                45,
                                TerminalANSI.BOLD + TerminalANSI.CYAN + "Contraseña" + TerminalANSI.RESET);

                escribir(4, 15, "");
                System.out.flush();
                visor.getAlineacion();
                visor.establecerTamaño(30, 15);
                visor.mostrar("imagenespro/cliente.png");

                escribir(
                                10,
                                44,
                                TerminalANSI.CYAN +
                                                "┌" + "─".repeat(20) + "┐" +
                                                TerminalANSI.RESET);
                for (int fila = 11; fila < 13; fila++) {
                        escribir(
                                        fila,
                                        44,
                                        TerminalANSI.CYAN +
                                                        "│" +
                                                        TerminalANSI.RESET);
                        }
                        for (int fila = 11; fila < 13; fila++){
                                escribir(
                                                fila,
                                                47,
                                                TerminalANSI.CYAN +
                                                                "│" +
                                                                TerminalANSI.RESET);
                }
                escribir(
                                13,
                                44,
                                TerminalANSI.CYAN +
                                                "└" + "─".repeat(20) + "┘" +
                                                TerminalANSI.RESET);

                dibujarMarco();

                TerminalANSI.goTo(10, 45);
                pantallaLectura.leerTexto("");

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