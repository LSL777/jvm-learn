package top.lslshiba.tcf;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class MultiCatch {
    public static void main(String[] args) {
        try {
            Method test = MultiCatch.class.getMethod("test");
            test.invoke(null);
        } catch (NoSuchMethodException | IllegalAccessException | InvocationTargetException e) {
            e.printStackTrace();
        }
    }

    public static void test() {
        System.out.println("ok");
    }
}
