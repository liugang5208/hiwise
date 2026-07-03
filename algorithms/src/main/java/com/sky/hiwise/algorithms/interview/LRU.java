package com.sky.hiwise.algorithms.interview;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;

public class LRU {

    /**
     * LRU 缓存实现
     * 问题描述：
     * 设计并实现一个 LRU (Least Recently Used) 缓存机制。它应该支持以下操作：
     *
     * get(key: int) -> int: 如果缓存中存在该 key，则返回该 key 的值，否则返回 -1。
     * put(key: int, value: int) -> None: 如果缓存中已存在该 key，则更新其值；如果不存在，则添加该 key 和 value。如果缓存已满，则应该移除最久未使用的 key 来为新添加的键值对腾出空间。
     * 要求：
     * 你需要在 O(1) 的时间复杂度内实现 get 和 put 方法。
     * 请考虑使用合适的数据结构来支持这些操作。
     */

    private Map<String, Integer> map;

    private int capacity;

    private Queue<String> queue;

    public LRU(int capacity) {
        this.capacity = capacity;
        map = new HashMap<>(capacity);
        queue = new LinkedList<>();
    }

    public int get(String key) {
        if (map.containsKey(key)) {
            queue.remove(key);
            queue.add(key);
            return map.get(key);
        }
        return -1;
    }

    public void put(String key, int value) {
        if (queue.size() > capacity) {
            String last = queue.poll();
            map.remove(last);
        }
        map.put(key, value);
        queue.add(key);
    }

}
