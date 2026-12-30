import java.util.*;

public class Solution {
    public int solution(int n) {
        int answer = 0;
        
        // 1. 자릿수를 반복문으로 나눠 다 더해주는 방식
        // while (n > 0) {
        //     answer += n % 10;
        //     n /= 10;
        // }
        
        // 2. n을 형변환하여 푸는 방식
//         String num = String.valueOf(n);
        
//         for (int i = 0; i < num.length(); i++) {
//             answer += num.charAt(i) - '0';
//         }
        
        // 3. Stream 메서드체이닝 연습
        answer = String.valueOf(n).chars().map(c -> c - '0').sum();

        return answer;
    }
}