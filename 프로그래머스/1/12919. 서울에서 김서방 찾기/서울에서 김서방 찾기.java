import java.util.*;

class Solution {
    public String solution(String[] seoul) {
        String answer = "";
        
        int indexNum = 0;
        
        indexNum = Arrays.asList(seoul).indexOf("Kim");
        
        answer = "김서방은 " + indexNum + "에 있다";
        
        return answer;
    }
}