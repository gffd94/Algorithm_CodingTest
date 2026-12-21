import java.util.*;

class Solution {
    public String solution(String s) {
        StringBuilder sb = new StringBuilder();
        char[] ch = s.toCharArray();
        int[] lc = new int[26];
        for(int i = 0; i < ch.length; i++) {
            lc[ch[i]-'a']++;
        }
        
        for(int i = 0; i < lc.length; i++){
            if(lc[i] == 1) {
                sb.append((char)(i+'a'));
            }
        }
        
        return sb.toString();
    }
}