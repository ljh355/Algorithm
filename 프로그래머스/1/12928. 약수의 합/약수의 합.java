class Solution {
    public int solution(int n) {
        int answer = 0;
        
        // 1. 기본적으로 n까지 모두 나눈 값을 sum하는 방식
        // for (int i = 1; i <= n; i++) {
        //     if (n % i == 0) {
        //         answer += i;
        //     }
        // }
        
        // 2. 효율 증가를 위해 제곱근까지만 확인
        // n의 조건이 3000 이하이기에 오버플로우 문제는 없겠지만
        // 매우 큰 수의 조건이라면 i * i 계산이 문제될 수 있을 가능성 존재
        // 따라서 미리 n의 sqrt를 구해둔 값으로 계산
        
        int nSqrt = (int)Math.sqrt(n);
        
        for (int i = 1; i <= nSqrt; i++) {
            if (n % i == 0) {
                answer += i;
                
                System.out.println(i);
                
                if (i != n / i) {
                    answer += (n / i);
                }
            }
        }
        
        return answer;
    }
}