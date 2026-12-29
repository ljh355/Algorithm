class Solution {
    public int solution(int num1, int num2) {
        int answer = 0;
        
        // 1. 1000을 먼저 곱해서 소수부를 버림처리하는 방식
        answer = num1 * 1000 / num2;
            
        // 2. 형 변환으로 푸는 방식
        // float cul = (float)num1 / (float)num2 * 1000;
        // answer = (int)cul;
        
        return answer;
    }
}