class Solution {
    public int[] solution(long n) {
        int[] answer = new int[String.valueOf(n).length()];
        int idx = 0;
        while(n/10 > 0){
            long temp = n%10;
            answer[idx++] = (int)temp;
            n = n/10;
        }
        answer[idx] = (int)n;
        return answer;
    }
}