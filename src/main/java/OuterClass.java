public class OuterClass {
    static {
        System.out.println("OuterClass init");
    }

    public static void main(String[] args) {
        System.out.println("OuterClass loading ...");
        OuterClass outerClass = new OuterClass();
        System.out.println("OuterClass loaded");

        InnerClass.sayHello();
    }

    public static class InnerClass {
        static {
            System.out.println("InnerClass init");
        }

        public static void sayHello() {
            System.out.println("InnerClass sayHello");
        }
    }
}
