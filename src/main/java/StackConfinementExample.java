public class StackConfinementExample {

    public static void main(String[] args) {
        StackConfinementExample example = new StackConfinementExample();
        // 启动3个线程并发执行process()
        for (int i = 0; i < 3; i++) {
            new Thread(() -> example.process()).start();
        }
    }

    public void process() {
        // 局部变量 counter 被封闭在当前线程的栈帧中
        int counter = 0;  // 基本类型，栈封闭安全
        for (int i = 0; i < 100; i++) {
            counter++;  // 每个线程独立执行此操作
        }
        System.out.println(Thread.currentThread().getName() + ": " + counter);
    }
}
