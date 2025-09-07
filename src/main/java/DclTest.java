import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;

public class DclTest {
    private static DclTest instance; // 无 volatile 修饰

    private int value; // 测试字段

    private DclTest() {
        // 模拟耗时操作，增加构造函数未完成时instance已被分配的可能性
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        this.value = 100; // 期望构造函数完成后value=100
    }

    public static DclTest getInstance() {
        if (instance == null) {
            synchronized (DclTest.class) {
                if (instance == null) {
                    instance = new DclTest();
                }
            }
        }
        return instance;
    }

    public int getValue() {
        return value;
    }

    // 测试代码
    public static void main(String[] args) throws InterruptedException {
        final int THREAD_COUNT = 1000;
        final CountDownLatch latch = new CountDownLatch(THREAD_COUNT);
        final AtomicInteger errorCount = new AtomicInteger(0);


        for (int i = 0; i < THREAD_COUNT; i++) {
            new Thread(() -> {
                DclTest s = DclTest.getInstance();
                if (s.getValue() != 100) { // 预期为100，若未初始化完成可能为0
                    errorCount.incrementAndGet();
                }
                latch.countDown();
            }).start();
        }

        latch.await();
        System.out.println("检测到错误次数: " + errorCount.get());
    }
}
