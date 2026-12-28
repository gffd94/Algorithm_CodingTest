import java.util.*;

class Solution {
    public long solution(long n) {
        String nStr = String.valueOf(n);
        char[] ch = nStr.toCharArray();
        Arrays.sort(ch);
        StringBuilder sb = new StringBuilder(new String(ch));
        sb.reverse();
        long answer = Long.parseLong(sb.toString());
        return answer;
    }
}