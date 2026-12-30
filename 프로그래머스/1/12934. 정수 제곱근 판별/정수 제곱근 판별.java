class Solution {
    public long solution(long n) {
        long answer = -1;
        
        long x = (long) Math.sqrt(n);
        
        if (x > 0 && x * x == n) {
            answer = (x+1)*(x+1);
        }

        return answer;
    }
}