class Solution {
    public int solution(int[] array) {
        int answer = 0;
        for(int x : array) {
            if(x == 0) continue;
            while(x > 0){
                int temp = x%10;
                if(temp == 7) {
                    answer++;
                }
                    x = x/10;
            }
        }
        return answer;
    }
}