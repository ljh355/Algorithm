import java.util.*;

class Solution {
    public long solution(long n) {
        long answer = 0;
        
        String str = String.valueOf(n);
        char[] charArr = str.toCharArray();
        
        Arrays.sort(charArr);
        
        // 뒤집기
        for (int i = 0; i < charArr.length; i++ ) {
            long a = (long) (charArr[i] - '0') * (long) Math.pow(10, i);
            answer += a;
        }
        
        return answer;
    }
}