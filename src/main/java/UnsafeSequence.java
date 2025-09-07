/**
 * 非线程安全的数值序列生成器
 */
public class UnsafeSequence {
    private int value = 1;

    public int getNext() {
        return value++;
    }

    public static void main(String[] args) {
        UnsafeSequence sequence = new UnsafeSequence();

        Thread thread1 = new Thread(() -> {
            for (int i = 0; i < 10000; i++) {
                System.out.println("thread1: " + sequence.getNext());
            }
        });
        Thread thread2 = new Thread(() -> {
            for (int i = 0; i < 10000; i++) {
                System.out.println("thread2: " + sequence.getNext());
            }
        });
        Thread thread3 = new Thread(() -> {
            for (int i = 0; i < 10000; i++) {
                System.out.println("thread3: " + sequence.getNext());
            }
        });
        Thread thread4 = new Thread(() -> {
            for (int i = 0; i < 10000; i++) {
                System.out.println("thread4: " + sequence.getNext());
            }
        });
        Thread thread5 = new Thread(() -> {
            for (int i = 0; i < 10000; i++) {
                System.out.println("thread5: " + sequence.getNext());
            }
        });

        thread1.start();
        thread2.start();
        thread3.start();
        thread4.start();
        thread5.start();
    }
}
