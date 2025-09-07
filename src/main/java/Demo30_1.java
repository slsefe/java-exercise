public class Demo30_1 {
    private static volatile boolean running = false;
    private static int count = 0;

    public static void main(String[] args) throws InterruptedException {
        Thread t1 = new Thread(() -> {
            while (!running) {
                count++;
            }
            System.out.println("count: " + count);
        });

        Thread t2 = new Thread(() -> {
            running = true;
            System.out.println("Thread t2: running updated to true");
        });

        t1.start();
        Thread.sleep(1000);
        t2.start();
        t1.join();
        t2.join();
    }
}