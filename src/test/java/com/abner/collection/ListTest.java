package com.abner.collection;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class ListTest {

    // 学习 ArrayList
    @Test
    public void testArrayList() {
        // List 是接口，ArrayList 是实现类 (多态)
        List<String> list = new ArrayList<>();
        list.add("Java");
        list.add("Go");

        System.out.println("ArrayList 扩容机制研究: " + list);
        // 你可以在这里断点调试，查看 elementData 数组的变化
    }

    // 学习 LinkedList
    @Test
    public void testLinkedList() {
        LinkedList<String> list = new LinkedList<>();
        list.addFirst("Header");

        System.out.println(list.get(0));
    }
}