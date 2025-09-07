public class StaticExample {
    public static int count;
    private final double PI = 3.14;

    public StaticExample() {
        count++;
    }

    public static void main(String[] args) {
        System.out.println(StaticExample.count);
        StaticExample staticExample = new StaticExample();
        System.out.println(staticExample.count);
    }

}


