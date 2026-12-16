package org.zabalburu.view;

public class PantallaCarga {

    
    public void mostrarCarga(String mensaje, int segundosDuracion) {
        int pasos = 20; // Número de veces que se actualizará el porcentaje
        long pausa = (segundosDuracion * 1000L) / pasos;

        try {
            for (int i = 0; i <= 100; i += (100 / pasos)) {
                System.out.print("\r" + mensaje + "... " + i + "%");
                System.out.flush();
                Thread.sleep(pausa);
            }
            System.out.println("\r" + mensaje + "... ¡Listo!   ");
        } catch (InterruptedException e) {
            // Si algo interrumpe la pausa, restauramos el estado del hilo
            Thread.currentThread().interrupt();
        }
    }
}
