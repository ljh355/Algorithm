import java.util.*;

class Solution {
    public String solution(String s) {
        String answer = "";
        
        char[] chars = s.toCharArray();
        
        Arrays.sort(chars);
        
        for (int i = 0, j = chars.length - 1; i < j; i++, j--) {
            char tmp = chars[i];
            chars[i] = chars[j];
            chars[j] = tmp;
        }
        
        for (int i = 0; i < chars.length; i++) {
            answer += chars[i];
        }
        
        return answer;
    }
}