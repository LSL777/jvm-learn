package top.lslshiba.polymorphism;

class Target {
    static {
        System.out.println("2. Target 类被初始化（解析过程的一部分）");
    }

    public void run() {
        System.out.println("3. Target.run() 方法被执行");
    }
}

/**
 * 验证解析可在初始化后开发
 */
public class LoaderTest {
    public static void main(String[] args) {
        System.out.println("1. LoaderTest 类初始化完成（main 方法开始执行）");
        new Target().run();
    }
}
