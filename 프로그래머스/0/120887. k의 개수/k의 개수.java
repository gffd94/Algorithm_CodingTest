class Solution {
    public int solution(int i, int j, int k) {
        int answer = 0;
        for(int s = i; s <= j; s++) {
            int num = s;
            while(num>0){
                int temp = num%10;
                if(temp == k) answer++;
                num = num/10;
            }
            
        }
        return answer;
    }
}