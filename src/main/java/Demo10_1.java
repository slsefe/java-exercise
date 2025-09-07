public class Demo10_1 {
    private final int value = 10; // 成员变量，声明时赋值
    private final int num2; // 成员变量

    public Demo10_1(int num2) {
        this.num2 = num2; // 构造函数中赋值
    }

    public double calculateArea(double radius) {
        final double pi = 3.14; // 局部变量，声明时赋值
        return pi * radius * radius;
    }

    public double calculateArea2(double radius) {
        final double pi;
        pi = 3.14; // 局部变量，先声明、后副职
        return pi * radius * radius;
    }
}
