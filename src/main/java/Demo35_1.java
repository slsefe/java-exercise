import org.openjdk.jol.info.ClassLayout;

public class Demo35_1 {
    private static final Object lock = new Object();

    public static void main(String[] args) throws InterruptedException {
        // 确保偏向锁开启（默认在 Java 15 前启用）
        System.out.println("===== 初始对象头 =====");
        System.out.println(ClassLayout.parseInstance(lock).toPrintable());

        // 主线程首次获取锁，触发偏向锁（偏向主线程）
        synchronized (lock) {
            System.out.println("===== 主线程获取锁后（偏向锁） =====");
            System.out.println(ClassLayout.parseInstance(lock).toPrintable());
        }

        // 等待 5 秒，确保偏向锁生效（JVM 启动后默认延迟开启偏向锁）
        Thread.sleep(5000);

        // 再次获取锁（偏向锁生效，无需 CAS 操作）
        synchronized (lock) {
            System.out.println("===== 主线程再次获取锁（仍为偏向锁） =====");
            System.out.println(ClassLayout.parseInstance(lock).toPrintable());
        }

        // 新线程尝试获取锁，导致偏向锁撤销，升级为轻量级锁
        Thread t = new Thread(() -> {
            synchronized (lock) {
                System.out.println("===== 新线程获取锁（轻量级锁） =====");
                System.out.println(ClassLayout.parseInstance(lock).toPrintable());
            }
        });
        t.start();
        t.join();
    }
}
