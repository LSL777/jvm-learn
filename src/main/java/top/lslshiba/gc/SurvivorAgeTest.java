package top.lslshiba.gc;

import java.util.ArrayList;
import java.util.List;

public class SurvivorAgeTest {
    public static void main(String[] args) {
        // 每个对象大约100KB
        int size = 1024 * 100;
        List<byte[]> holder = new ArrayList<>();

        for (int j = 0; j < 20; j++) {
            // 每轮创建40MB对象
            for (int i = 0; i < 400; i++) {
                byte[] b = new byte[size];
                holder.add(b);
            }
            if (holder.size() > 2000) {
                // 清除一部分引用，让对象进入Survivor区
                holder.subList(0, 1000).clear();
            }

            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        System.out.println("Done.");
    }
}
