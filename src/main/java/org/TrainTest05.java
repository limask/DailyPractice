package org;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;

public class TrainTest05 {
    public class Test{
        public boolean isValid(String s){
            //使用Deque工具作为临时遍历工具
            Deque<Character> stack = new ArrayDeque<>();
            for (char c : s.toCharArray()) {
                if (c == '(' || c == '[' || c == '{') {
                    stack.push(c);
                } else {
                    if (stack.isEmpty()) return false;
                    char top = stack.pop();
                    if (c == ')' && top != '(') return false;
                    if (c == ']' && top != '[') return false;
                    if (c == '}' && top != '{') return false;
                }
            }
            return stack.isEmpty(); // 必须全部弹出才算合法
        }





    }

}
