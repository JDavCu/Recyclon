package org.zabalburu.view;

import java.util.Scanner;

import org.zabalburu.ichueca.terminalUtils.utils.TerminalANSI;

public class PantallaLectura {

    private final Scanner scanner;

    public PantallaLectura(Scanner scanner) {
        this.scanner = scanner;
    }

    public String leerTexto(int a, int b) {
        String texto;
        do {

            System.out.print(TerminalANSI.goTo(a, b));
            System.out.flush();
            texto = scanner.nextLine();
        } while (texto.isEmpty());
        return texto;
    }

    public int leerEntero(String mensaje) {
        System.out.println(mensaje);
        while (!scanner.hasNextInt()) {
            System.out.println("Debe ser un numero entero." + mensaje);
            scanner.nextLine();
        }
        int valor = scanner.nextInt();
        scanner.nextLine();
        return valor;
    }

    public double leerDouble(String mensaje) {
        System.out.println(mensaje);
        while (!scanner.hasNextDouble()) {
            System.out.println("Debe ser un numero decimal." + mensaje);
            scanner.nextLine();
        }
        double valor = scanner.nextDouble();
        scanner.nextLine();
        return valor;

    }
    public String leerPassword(int fila, int columna){
    String texto;
    do {
        System.out.print(TerminalANSI.goTo(fila, columna));
        System.out.print("\u001B[8m");   // texto oculto
        System.out.flush();
        texto = scanner.nextLine();
        System.out.print("\u001B[0m");   // volver a normal
    } while (texto.isEmpty());
    System.out.print(TerminalANSI.goTo(fila, columna) + "*".repeat(texto.length()));
    System.out.flush();
    return texto;
}
}
