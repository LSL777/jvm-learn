package top.lslshiba.memorystructure;

/**
 * 局部变量的线程安全问题
 * @author lsl
 */
public class VirtualStackThreadSafe {

    public static void main(String[] args) {
        m1();

        StringBuilder sb = new StringBuilder();
        sb.append(4);
        sb.append(5);
        sb.append(6);
        new Thread(()->{
            try {
                m2(sb);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }).start();
        System.out.println(sb);
        StringBuilder shared = m3();
        new Thread(() -> shared.append("x")).start();
        new Thread(() -> shared.append("y")).start();
        System.out.println(shared);
    }

    public static void m1() {
        // 线程安全 因为sb自始至终没有逃离方法作用范围
        StringBuilder sb = new StringBuilder();
        sb.append(1);
        sb.append(2);
        sb.append(3);
        System.out.println(sb);
    }

    public static void m2(StringBuilder sb) throws InterruptedException {
        // sb线程不安全，因为在方法外部可以有其他线程进行修改
        sb.append(1);
        sb.append(2);
        sb.append(3);
        Thread.sleep(10L);
        System.out.println(sb);
    }

    public static StringBuilder m3() {
        // 线程不安全 因为返回值可能会被多个线程修改
        StringBuilder sb = new StringBuilder();
        sb.append(1);
        sb.append(2);
        sb.append(3);
        return sb;
    }
}
