package top.lslshiba.tcf;

public class MultiSingleCatch {

    public static void main(String[] args) {
        int i = 0;
        try {
//            因为异常出现时，只能进入 Exception table 中一个分支，所以局部变量表 slot 2 位置被共用
//            multi -catch 的情况
            i = 10;
        } catch (ArithmeticException e) {
            i = 30;
        } catch (NullPointerException e) {
            i = 40;
        } catch (Exception e) {
            i = 50;
        }
    }
}
