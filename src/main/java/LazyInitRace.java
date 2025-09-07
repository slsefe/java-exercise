/**
 * 延迟初始化，实现单例，线程不安全
 */
public class LazyInitRace {
    private Sequence instance;

    /**
     *
     * @return
     */
    public Sequence getInstance() {
        // 2个线程同时执行getInstance方法，
        if (instance == null) {
            instance = new Sequence();
        }
        return instance;
    }

}
