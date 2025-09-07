public class Demo34_1 {
    private int count = 0;

    public synchronized void increment() {
        count++;
    }

    public synchronized void decrement(int value) {
        count--;
    }

    public static void main(String[] args) throws InterruptedException {
        Demo34_1 counter = new Demo34_1();
        Thread thread1 = new Thread(() -> {
            for (int i = 0; i < 10000; i++) {
                counter.increment();
            }
        });

        Thread thread2 = new Thread(() -> {
            for (int i = 0; i < 10000; i++) {
                counter.decrement(1);
            }
        });
        thread1.start();
        thread2.start();
        thread1.join();
        thread2.join();
        System.out.println(counter.count);
    }
}
