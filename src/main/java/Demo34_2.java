public class Demo34_2 {
    private static int count = 0;

    public static synchronized void increment() {
        count++;
    }

    public static synchronized void decrement() {
        count--;
    }

    public static void main(String[] args) throws InterruptedException {
        // 线程1：调用静态方法增加1000次
        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                Demo34_2.increment();
            }
        });

        // 线程2：调用静态方法减少1000次
        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                Demo34_2.decrement();
            }
        });

        t1.start();
        t2.start();
        t1.join();
        t2.join();

        // 预期结果：0 (1000 - 1000)
        System.out.println("最终计数：" + Demo34_2.count);
    }
}

