import java.util.Arrays;

class Solution {
    public double solution(int[] arr) {
        double answer = 0;
        
        // 1. 향상된 for문과 배열의 길이을 활용한 풀이
        // for(int item : arr) {
        //     answer += item;
        // }
        
        answer /= arr.length;
        
        // 2. Stream의 메서드체이닝을 활용 (상단에 import java.util.Arrays; 를 추가해야 함)
        // orElse(0.0)은 비어있는 경우 0.0을 반환
        // orElseThrow()로 예외 발생을 시킬 수도 있음
        answer = Arrays.stream(arr).average().orElse(0.0);
        
        return answer;
    }
}