class Solution {
    public int solution(int n) {
        int answer = 0;
        for(int i = 1; i * i <= n; i++) {
            if(isDivisor(i,n)){
                if(i != n/i){
                    answer += (i+n/i);
                }else {
                    answer += i;
                }
            }
        }
        return answer;
    }
    
    private boolean isDivisor(int i, int n) {
        return n%i == 0;
    }
}