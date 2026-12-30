class Solution {
    public int solution(int n) {
        int answer = 0;
        
        // 1. 기본적으로 n까지 모두 나눈 값을 sum하는 방식
        for (int i = 1; i <= n; i++) {
            if (n % i == 0) {
                answer += i;
            }
        }
        
        return answer;
    }
}