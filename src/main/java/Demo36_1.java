import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Demo36_1 {
    Lock lock = new ReentrantLock();
    private int seq = 1;

    public int getEvenSeq() {
        lock.lock();
        try {
            // ...省略其他操作...
            if (seq%2 == 1) {
                increment();
            }
            return seq;
        } finally {
            lock.unlock();
        }
    }

    public void increment() {
        lock.lock();
        seq++;
        lock.unlock();
    }

    public static void main(String[] args) {
        Demo36_1 demo36_1 = new Demo36_1();
        new Thread(demo36_1::getEvenSeq).start();
        System.out.println("demo36_1.seq = " + demo36_1.seq);
    }
}
