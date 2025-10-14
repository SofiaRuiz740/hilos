package hilos;
import javax.swing.JOptionPane;
public class GestionEntradas implements Runnable {
    @Override
    public void run() {
        for (int persona = 1; persona <= 10; persona++) {
            JOptionPane.showMessageDialog(null,
                    Thread.currentThread().getName() + ": persona #" + persona + " ha ingresado al parque.",
                    "Aviso de confirmación",
                    JOptionPane.INFORMATION_MESSAGE
            );
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        JOptionPane.showMessageDialog(null,
                Thread.currentThread().getName() + ": ha terminado el ingreso de visitantes",
                "Aviso de entrada",
                JOptionPane.INFORMATION_MESSAGE);
    }
}
