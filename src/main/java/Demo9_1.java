import org.openjdk.jol.info.ClassLayout;

public class Demo9_1 {
    public static void main(String[] args) {
        MyObject instance = new MyObject();
        System.out.println("instance = " + instance);
        System.out.print(ClassLayout.parseClass(MyObject.class).toPrintable());
//        System.out.print(ClassLayout.parseInstance(instance).toPrintable());
    }
}


class MyObject {
    private long b;
    private int a;
    private Integer e;

    private static final int s = 1;

}