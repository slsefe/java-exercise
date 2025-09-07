/**
 * 主线程启动读线程，然后将number设为42，将ready设为true。读线程一直循环直到发现ready的值变为true，然后输出number的值
 */
public class VisibilityProblemExample {
    // 共享变量，未使用volatile确保可见性
    private static boolean flag = false;

    public static void main(String[] args) {
        // 线程A：1秒后修改flag为true
        new Thread(() -> {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
            }
            flag = true;
            System.out.println("Thread A: Flag updated to true");
        }).start();


        // 线程B：循环检测flag是否为true
        new Thread(() -> {
            while (!flag) {
                Thread.yield(); // 防止JIT优化
                // 空循环，依赖flag可见性
            }
            System.out.println("Thread B: Detected flag is true!");
        }).start();
    }
}

