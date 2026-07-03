package com.sky.hiwise.algorithms.leetcode.backtracking;

import java.util.ArrayList;
import java.util.List;

public class GenerateParenthesis22 {

    /**
     * 数字 n 代表生成括号的对数，请你设计一个函数，用于能够生成所有可能的并且 有效的 括号组合。
     * 示例 1：
     * 输入：n = 3
     * 输出：["((()))","(()())","(())()","()(())","()()()"]
     * @param n
     * @return
     */
    public List<String> res = new ArrayList<>();
    public List<String> generateParenthesis(int n) {
        backtrace(n, 0, 0, "");
        return res;
    }

    public void backtrace(int n, int left, int right, String str) {
        if (left == n && right == n) {
            res.add(str);
            return;
        }
        if (left < n) {
            backtrace(n, left + 1, right, str + "(");
        }
        if (right < left) {
            backtrace(n, left, right + 1, str + ")");
        }
    }

    public static void main(String[] args) {
        GenerateParenthesis22 gp = new GenerateParenthesis22();
        System.out.println(gp.generateParenthesis(3));
    }

}
