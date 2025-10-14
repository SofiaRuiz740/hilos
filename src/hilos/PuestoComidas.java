package hilos;

public class PuestoComidas implements Runnable {
    @Override
    public void run() {
        for (int cliente = 1; cliente <= 8; cliente++) {
            System.out.println(Thread.currentThread().getName() + ": atendiendo cliente #" + cliente);
            try {
                Thread.sleep(2000); // 2 segundos por cliente
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
