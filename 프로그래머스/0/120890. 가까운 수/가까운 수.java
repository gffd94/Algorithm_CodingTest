import java.util.*;
class Solution {
    public int solution(int[] array, int n) {
        int answer = 0;
        int max = Integer.MAX_VALUE;
        Arrays.sort(array);
        for(int i = 0; i < array.length; i++) {
            int temp = Math.min(max, Math.abs(n-array[i]));
            if(temp != max) {
                answer = array[i];
                max = temp;
            }
        }
        return answer;
    }
}