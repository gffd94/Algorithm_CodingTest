class Solution {
    public int solution(int n) {
        
        int k = gcd(n,6);
        
        int cm = n*6 / k;
        
        return cm/6;
    }
    
    private int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a%b);
    }
}