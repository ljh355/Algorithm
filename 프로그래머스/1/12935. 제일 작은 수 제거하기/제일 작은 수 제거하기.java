import java.util.*;

class Solution {
    public int[] solution(int[] arr) {
        int[] answer = new int[arr.length - 1];
        
        int min = Arrays.stream(arr).min().getAsInt();
        
        if (arr.length == 1) {
            return new int[]{-1};
        }
        
        answer = Arrays.stream(arr).filter(x -> x != min).toArray();
        
        System.out.println(min);
        
        return answer;
    }
}