package top.lslshiba.gc;

import java.util.ArrayList;
import java.util.List;

/**
 * @author lsl
 * -Xms20m -Xmx20m -Xmn10m -XX:SurvivorRatio=8 -XX:TargetSurvivorRatio=50 -XX:+UseSerialGC
 * -XX:+PrintGCDetails -XX:+PrintTenuringDistribution -verbose:gc -XX:MaxTenuringThreshold=15
 */
public class AgePromotionDemo {
    static class MemoryObject {
        byte[] data = new byte[64 * 1024]; // 每个对象约 64KB
    }

    public static void main(String[] args) throws InterruptedException {
        // 目标：让 Survivor 区中某一年龄对象的总大小超过阈值
        List<MemoryObject> list = new ArrayList<>();
        for (int i = 0; i < 30; i++) {
            // 每次循环分配 30 个对象，触发 Minor GC
            for (int j = 0; j < 3; j++) {
                list.add(new MemoryObject());
            }
            // 让 GC 有机会执行
            Thread.sleep(50);
        }
        System.out.println("程序结束");
    }
}
