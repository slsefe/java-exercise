public class ThreadLocalDemo {
    // 定义 ThreadLocal 变量（初始化事务ID为1000，每个线程独立递增）
    private static final ThreadLocal<Integer> transactionId = ThreadLocal.withInitial(() -> 1000);

    public static void main(String[] args) {
        // 主线程生成ID
        System.out.println("Main Thread ID: " + generateNextId()); // 1001

        // 子线程1独立生成ID
        new Thread(() -> {
            System.out.println("Thread-1 ID-1: " + generateNextId()); // 1001
            System.out.println("Thread-1 ID-2: " + generateNextId()); // 1002
        }).start();

        // 子线程2独立生成ID
        new Thread(() -> {
            System.out.println("Thread-2 ID-1: " + generateNextId()); // 1001
        }).start();

    }

    // 生成下一个事务ID（线程安全）
    public static int generateNextId() {
        transactionId.set(transactionId.get() + 1);
        return transactionId.get();
    }


}
