import java.util.*;

class Solution {
    public String solution(String letter) {
        String[] morse = {".-","-...","-.-.","-..",".","..-.","--.","....","..",".---","-.-",".-..","--","-.","---",".--.","--.-",".-.","...","-","..-","...-",".--","-..-","-.--","--.."};
        String alpha = "abcdefghijklmnopqrstuvwxyz";

        Map<String, String> map = new HashMap<>();
        for (int i = 0; i < 26; i++) {
            map.put(morse[i], String.valueOf(alpha.charAt(i)));
        }

        StringBuilder answer = new StringBuilder();
        for (String code : letter.split(" ")) {
            answer.append(map.get(code));
        }
        return answer.toString();
    }
}