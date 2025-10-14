package hilos;

public class Rueda implements Runnable {
    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(Thread.currentThread().getName() + ": giro #" + i);
            try {
                Thread.sleep(3000); // 3 segundos por giro
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
