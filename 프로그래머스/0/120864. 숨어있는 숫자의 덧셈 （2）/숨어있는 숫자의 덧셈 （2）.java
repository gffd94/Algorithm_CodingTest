
class Solution {
    public int solution(String my_string) {
        int answer = 0;
        int temp = 0;
        for(int i = 0; i < my_string.length(); i++) {
            char c = my_string.charAt(i);
            if(Character.isDigit(c)) {
                temp = temp*10;
                temp += c - '0';                
            } else {
                answer += temp;
                temp = 0;
            }
        }
        answer += temp;
        return answer;
    }
}