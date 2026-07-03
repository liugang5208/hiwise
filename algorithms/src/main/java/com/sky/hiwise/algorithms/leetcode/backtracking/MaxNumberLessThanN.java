package com.sky.hiwise.algorithms.leetcode.backtracking;

import java.util.Arrays;

public class MaxNumberLessThanN {

    /**
     * 数组A中给定可以使用的1~9的数，返回由A数组中的元素组成的小于n的最大数。
     * 例如A={1, 2, 4, 9}，x=2533，返回2499
     */

    private int res = 0;
    private int len;
    private int target;
    public int maxNumberLessThanN(int[] nums, int n) {
        Arrays.sort(nums);
        len = (n + "").length();
        System.out.println(len);
        target = n;
        dfs(nums, 0, 0);

        return res;
    }

    public void dfs(int[] nums, int cur, int curLen) {
        if (cur < target) {
            res = Math.max(res, cur);
        }
        if (curLen == len) {
            return;
        }
        for (int i = nums.length - 1; i >= 0; i -- ) {
            int next = cur * 10 + nums[i];
            if (next >= target) {
                continue;
            }
            dfs(nums, next, curLen + 1);
        }
    }

    public static void main(String[] args) {
        int target= 2533;
        int[] candidate={1,2,4,9};
        System.out.println((new MaxNumberLessThanN()).maxNumberLessThanN(candidate, target));
    }


}
