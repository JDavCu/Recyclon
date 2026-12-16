package org.zabalburu.view;

import java.util.Scanner;

public class PantallaLectura {
    
     private final Scanner scanner;

     public PantallaLectura(Scanner scanner){
        this.scanner = scanner;
     }

     public String leerTexto(String mensaje){
        String texto;
        do{
            System.out.println(mensaje);
            texto = scanner.nextLine().trim();
        }while(texto.isEmpty());
        return texto;
    }

    public int leerEntero(String mensaje){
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
        while(!scanner.hasNextDouble()){
            System.out.println("Debe ser un numero decimal." + mensaje);
            scanner.nextLine();
        }
        double valor = scanner.nextDouble();
        scanner.nextLine();
        return valor; 
        
    }
}
