package hilos;

public class CasaTerror implements Runnable {
    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(Thread.currentThread().getName() + ": grupo #" + i + " ha entrado.");
            try {
                Thread.sleep(2000); // simula tiempo dentro de la atracción
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            System.out.println(Thread.currentThread().getName() + ": grupo #" + i + " ha salido gritando!");
        }
    }
}
