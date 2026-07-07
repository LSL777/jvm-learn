package top.lslshiba.gc;

import java.util.ArrayList;
import java.util.List;

/**
 * @author lsl
 * -Xms20m -Xmx20m -Xmn10m -XX:+UseSerialGC -XX:+PrintGCDetails -verbose:gc
 */
public class BigObjAge {

    public static void main(String[] args) {
        List<byte[]> list = new ArrayList<>();
        list.add(new byte[8 * 1024 * 1024]);
    }
}
