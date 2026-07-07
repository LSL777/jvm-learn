package top.lslshiba.tcf;

public class SwallowExceptionDemo {
    public static void main(String[] args) {
//        int result = test();
//        System.out.println(result);
//        System.out.println(test3());
        System.out.println(test4());
    }

    public static StringBuilder test4() {
        StringBuilder sb = new StringBuilder("hello");
        try {
            return sb; // 返回引用
        } finally {
            sb.append(" world"); // 修改对象内容
        }
        // 返回"hello world"
    }

    public static int test() {
        try {
            int i = 1 / 0;
            return 10;
        } finally {
            return 20;
        }
    }

    public static int test3() {
        int x = 1;
        try {
            return x; // 这里已经确定了返回值是1（复制到返回槽）
        } finally {
            x = 2; // 修改x，但不会影响返回值
            System.out.println("finally code block: x = " + x); // 输出2
        }
        // 最终返回1
    }
}
