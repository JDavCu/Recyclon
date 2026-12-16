package org.zabalburu.view;

import java.lang.ModuleLayer.Controller;
import java.util.Scanner;

public class VistaConsola{

    private final Controller controlador;

    private final Scanner scanner;

    public VistaConsola(Controller controlador, Scanner scanner){

        this.controlador = controlador;
        this.scanner = scanner; 
    }

    private String leerTexto(String mensaje){
        String texto;
        do{
            System.out.println(mensaje);
            texto = scanner.nextLine().trim();
        }while(texto.isEmpty());
        return texto;
    }

    private int leerEntero(String mensaje){
        System.out.println(mensaje);
        while (!scanner.hasNextInt()) {
            System.out.println("Debe ser un numero entero." + mensaje);
            scanner.nextLine();
        }
        int valor = scanner.nextInt();
        scanner.nextLine();
        return valor;
    }

    private double leerDouble(String mensaje) {
        System.out.println(mensaje);
        while(!scanner.hasNextDouble()){
            System.out.println("Debe ser un numero decimal." + mensaje);
            scanner.nextLine();
        }
        double valor = scanner.nextDouble();
        scanner.nextLine();
        return valor; 
        
    }

    public void inicioTrabajador(){
        
    }

    public void mostrarMenu(){
        
    }


}