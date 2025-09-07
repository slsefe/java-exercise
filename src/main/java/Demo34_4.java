public class Demo34_4 {
    private int increaseNum = 0;
    private int decreaseNum = 0;


    private final Object obj1 = new Object();
    private final Object obj2 = new Object();

    public void increment() {
        synchronized (obj1) {
            increaseNum++;
        }
    }

    public void decrement() {
        synchronized (obj2) {
            decreaseNum--;
        }
    }
}
