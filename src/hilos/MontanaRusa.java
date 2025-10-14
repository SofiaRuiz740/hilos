package hilos;

public class MontanaRusa implements Runnable {
    @Override
    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println(Thread.currentThread().getName() + ": dando vuelta #" + i);
            try {
                Thread.sleep(4000); // 4 segundos por vuelta
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
