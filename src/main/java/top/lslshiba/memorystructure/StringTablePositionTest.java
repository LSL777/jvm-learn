package top.lslshiba.memorystructure;

import java.util.ArrayList;
import java.util.List;

/**
 * @author lsl
 * -Xmx10m -XX:-UseGCOverheadLimit
 */
public class StringTablePositionTest {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        int j = 0;
        try {
            for (int i = 0; i < 260000; i++) {
                list.add(String.valueOf(i).intern());
                j++;
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            System.out.println(j);
        }
    }

}



