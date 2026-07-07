package top.lslshiba.memorystructure;

/**
 * @author lsl
 */
public class EscapeAnalysisTest {
    public static void main(String[] args) {
        long start = System.currentTimeMillis();
        for (int i = 0; i < 1000000; i++) {
            alloc();
        }
        long end = System.currentTimeMillis();
        System.out.println(end - start);
        try {
            Thread.sleep(100000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    private static void alloc() {
        User user = new User();
    }

    static class User {}
}
