package org.zabalburu.view;

import java.util.List;
import java.util.Scanner;

import org.zabalburu.DAO.CuentasTrabajadoresDAO;
import org.zabalburu.controller.Controller;
import org.zabalburu.domain.CuentasTrabajadores;
import org.zabalburu.ichueca.terminalUtils.utils.TerminalANSI;
import org.zabalburu.ichueca.terminalUtils.utils.VisorImagenes;
import org.zabalburu.view.PantallaLectura;

public class PantallaInicio {

        private final Controller controlador;
        private final VisorImagenes visor;
        private final Scanner scanner;
        private final PantallaLectura pantallaLectura;
        private String usuario;
        private String contrasena;

        public PantallaInicio(Scanner scanner, PantallaLectura pantallaLectura, Controller controlador) {

                this.controlador = controlador;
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

                usuario = pantallaLectura.leerTexto(11, 45);
                contrasena = pantallaLectura.leerTexto(15, 45);

                System.out.println(
                                TerminalANSI.RESET +
                                                TerminalANSI.CLEAR_SCREEN +
                                                TerminalANSI.GO_HOME);

                verificacionUsuario();

                System.out.print(TerminalANSI.goTo(26, 1));
                System.out.flush();

        }

        public void UsuarioIncorrecto() {

                System.out.println(
                                TerminalANSI.RESET +
                                                TerminalANSI.CLEAR_SCREEN +
                                                TerminalANSI.GO_HOME);

                escribir(
                                5,
                                15,
                                TerminalANSI.BOLD + TerminalANSI.CYAN + "Usuario o Contraseña incorrecta"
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

                escribir(
                                5,
                                15,
                                TerminalANSI.BOLD + TerminalANSI.CYAN + "Usuario o Contraseña Correcta"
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

        public void verificacionUsuario() {
                if (controlador.verificarLogin(usuario, contrasena)) {
                        UsuarioCorrecto();
                } else {
                        UsuarioIncorrecto();
                }
        }

        public static void main(String[] args) {
                Scanner sc = new Scanner(System.in);

                PantallaInicio vc = new PantallaInicio(sc, new PantallaLectura(sc), null);

                vc.inicioTrabajador();
        }
}