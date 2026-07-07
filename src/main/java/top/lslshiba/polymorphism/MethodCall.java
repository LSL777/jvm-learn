package top.lslshiba.polymorphism;

/**
 * 方法调用字节码解析
 */
public class MethodCall {

    public MethodCall() {}

    private void test1() {}

    private final void test2() {}

    public void test3() {}

    public static void test4() {}

    public static void main(String[] args) {
        MethodCall mc = new MethodCall();
        mc.test1();
        mc.test2();
        mc.test3();
        mc.test4();
        MethodCall.test4();
    }
}

/**
 *  0 new #2 <polymorphism/MethodCall>
 *  3 dup
 *  4 invokespecial #3 <polymorphism/MethodCall.<init> : ()V>
 *  7 astore_1
 *  8 aload_1
 *  9 invokespecial #4 <polymorphism/MethodCall.test1 : ()V>
 * 12 aload_1
 * 13 invokespecial #5 <polymorphism/MethodCall.test2 : ()V>
 * 16 aload_1
 * 17 invokevirtual #6 <polymorphism/MethodCall.test3 : ()V>
 * 20 aload_1
 * 21 pop
 * 22 invokestatic #7 <polymorphism/MethodCall.test4 : ()V>
 * 25 invokestatic #7 <polymorphism/MethodCall.test4 : ()V>
 * 28 return
 * 从上面字节码中可以看到，test1()、test2()都是调用了invokeSpecial指令，类名.test4()调用了invokeStatic指令，因为这三个方法都是private或者静态方法
 * 在编译期就可以唯一确定，通过 对象实例.静态方法名()调用静态方法，会先将对象实例压入操作数栈，之后发现是静态方法，所以立刻出栈，调用静态方法
 */
