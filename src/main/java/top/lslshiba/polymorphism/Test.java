package top.lslshiba.polymorphism;


class Parent {
    public void test() {
    }
}

class Son extends Parent {
    static {
        System.out.println("Son init");
    }

    @Override
    public void test() {
    }
}

public class Test {
    public static void main(String[] args) {
        Parent p = null;
        // 无法走到的调用
        if (1 > 99) {
            p.test();
        }
        System.err.println("程序退出，Son从未初始化");
    }
}