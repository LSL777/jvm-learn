package top.lslshiba.tcf;

import com.alibaba.fastjson2.JSON;

import java.util.ArrayList;
import java.util.List;

public class GenericErasureDemo {

    public static void main(String[] args) {
        List<String> list1 = new ArrayList<>();
        List<Integer> list2 = new ArrayList<>();
        System.out.println(list1.getClass() == list2.getClass());
        System.out.println(list1.getClass().equals(list2.getClass()));

        String s = "['a', 'b']";
        List<Integer> list = JSON.parseObject(s, List.class);
        System.out.println(list.get(0));
        System.out.println(list.get(0) + 1);
    }
}
