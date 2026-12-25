import java.util.*;

class Solution {
    public String solution(int age) {
        String answer = "";
        String alpha = "abcdefghij";
        Deque<Integer> stack = new ArrayDeque<>();
        while(age>0){
            int num = age%10;
            stack.push(num);
            age = age/10;
        }
        while(!stack.isEmpty()){
            int idx = stack.pop();
            answer += alpha.charAt(idx);
        }
        return answer;
    }
}