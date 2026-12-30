class Solution {
    public int solution(int n) {
        int answer = 0;
        
        // 1. 기본 풀이
        // for (int i = 2; i <= n; i++) {
        //     if (n % i == 1) {
        //         answer = i;
        //         break;
        //     }
        // }
        
        // 2. 수학적으로 제곱근까지 답이 나오지 않으면 소수
        // 소수인 경우의 효율 증가를 위한 코드
        int nSqrt = (int)Math.sqrt(n);
        
        for (int i = 2; i <= nSqrt; i++) {
            if (n % i == 1) {
                answer = i;
                break;
            }
            
            if (i == nSqrt) {
                answer = n - 1;
            }
        }
        
        return answer;
    }
}