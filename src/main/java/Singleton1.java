/**
 * 双重检查锁 实现的单例
 */
public class Singleton1 {
    private static volatile Singleton1 instance;
    private final int value;

    private Singleton1(int value) {
        this.value = value;
    }

    public static Singleton1 getInstance() {
        if (instance == null) {
            synchronized (Singleton1.class) {
                if (instance == null) {
                    instance = new Singleton1(11);
                }
            }
        }
        return instance;
    }

    public static void main(String[] args) {
        Singleton1 instance1 = Singleton1.getInstance();
        Singleton1 instance2 = Singleton1.getInstance();
        System.out.println(instance1 == instance2);

    }

    // 省略其他方法，比如value的getter方法
}