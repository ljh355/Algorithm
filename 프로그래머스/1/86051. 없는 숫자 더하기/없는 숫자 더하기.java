import java.util.*;

class Solution {
    public int solution(int[] numbers) {
        int answer = 0;
        
        Arrays.sort(numbers);
        
        for (int i = 1; i < 10; i++) {
            if (Arrays.binarySearch(numbers, i) < 0) {
                answer += i;
            }
        }
        
        return answer;
    }
}