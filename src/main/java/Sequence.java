import java.util.concurrent.atomic.AtomicInteger;

public class Sequence {
    private int value = 1;

    private final AtomicInteger atomicInteger = new AtomicInteger();

    // 使用 synchronized 将getNext变为一个同步方法，线程安全
    public synchronized int getNext() {
        return value++;
    }

    // 使用原子类，将++操作变为原子操作
    public int increment() {
        return atomicInteger.incrementAndGet();
    }

    public static void main(String[] args) {
//        testGetNext();
        testIncrement();
    }

    private static void testIncrement() {
        Sequence sequence = new Sequence();
        Thread thread1 = new Thread(() -> {
            for (int i = 0; i < 10000; i++) {
                System.out.println("thread1: " + sequence.increment());
            }
        });
        Thread thread2 = new Thread(() -> {
            for (int i = 0; i < 10000; i++) {
                System.out.println("thread2: " + sequence.increment());
            }
        });
        Thread thread3 = new Thread(() -> {
            for (int i = 0; i < 10000; i++) {
                System.out.println("thread3: " + sequence.increment());
            }
        });
        Thread thread4 = new Thread(() -> {
            for (int i = 0; i < 10000; i++) {
                System.out.println("thread4: " + sequence.increment());
            }
        });
        Thread thread5 = new Thread(() -> {
            for (int i = 0; i < 10000; i++) {
                System.out.println("thread5: " + sequence.increment());
            }
        });

        thread1.start();
        thread2.start();
        thread3.start();
        thread4.start();
        thread5.start();
    }

    private static void testGetNext() {
        Sequence sequence = new Sequence();

        Thread thread1 = new Thread(() -> {
            for (int i = 0; i < 10000; i++) {
                System.out.println("thread1: sequence.getNext() = " + sequence.getNext());
            }
        });
        Thread thread2 = new Thread(() -> {
            for (int i = 0; i < 10000; i++) {
                System.out.println("thread2: sequence.getNext() = " + sequence.getNext());
            }
        });
        Thread thread3 = new Thread(() -> {
            for (int i = 0; i < 10000; i++) {
                System.out.println("thread3: sequence.getNext() = " + sequence.getNext());
            }
        });
        Thread thread4 = new Thread(() -> {
            for (int i = 0; i < 10000; i++) {
                System.out.println("thread4: sequence.getNext() = " + sequence.getNext());
            }
        });
        Thread thread5 = new Thread(() -> {
            for (int i = 0; i < 10000; i++) {
                System.out.println("thread5: sequence.getNext() = " + sequence.getNext());
            }
        });

        thread1.start();
        thread2.start();
        thread3.start();
        thread4.start();
        thread5.start();
    }
}
