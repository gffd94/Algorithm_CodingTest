import java.util.*;

class Solution {
    public String solution(String my_string) {
        StringBuilder sb = new StringBuilder();
        HashSet<Character> set = new HashSet<>();
        for(char c : my_string.toCharArray()) {
            if(set.contains(c)) {
                continue;
            } else {
                set.add(c);
                sb.append(c);
            }
            
        }
        return sb.toString();
    }
}