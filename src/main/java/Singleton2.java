// 静态内部类 实现 单例
public class Singleton2 {
    private Singleton2() {
    }

    private static class SingletonHolder {
        public static final Singleton2 instance = new Singleton2();
    }

    public static Singleton2 getInstance() {
        return SingletonHolder.instance;
    }

}
