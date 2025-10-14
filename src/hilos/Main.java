package hilos;
import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        Thread casaTerror = new Thread(new CasaTerror(),"Casa del terror" );
        Thread montanaRusa = new Thread(new MontanaRusa(),"Montaña rusa");
        Thread rueda = new Thread(new Rueda(),"Rueda");
        Thread gestionEntradas = new Thread(new GestionEntradas(),"Gestion Entradas");
        Thread puestoComidas = new Thread(new PuestoComidas(),"Puesto Comidas");

        gestionEntradas.start();
        try {
            gestionEntradas.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        casaTerror.start();
        montanaRusa.start();
        rueda.start();
        puestoComidas.start();

    try {
        casaTerror.join();
        montanaRusa.join();
        rueda.join();
        puestoComidas.join();
    } catch (InterruptedException e) {
        e.printStackTrace();
    }

    JOptionPane.showMessageDialog(
                null,
                """
                Todas las atracciones han cerrado por hoy.
                
                Montaña Rusa ha terminado su recorrido.
                Casa del Terror ha cerrado por hoy.
                Rueda de la Fortuna se ha detenido.
                Puesto de Comidas ha cerrado la cocina.
                
                ¡Gracias por visitar el parque!
                """,
                "Cierre del Parque",
            JOptionPane.INFORMATION_MESSAGE
        );
}}