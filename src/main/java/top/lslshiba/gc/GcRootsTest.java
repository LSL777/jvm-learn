package top.lslshiba.gc;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * @author lsl
 */
public class GcRootsTest {
    public static void main(String[] args) throws IOException {
        List<Object> list = new ArrayList<>();
        list.add("a");
        list.add("b");
        System.out.println(1);
        System.in.read();

        list = null;
        System.out.println(2);
        System.in.read();
        System.out.println("end");
    }
}
