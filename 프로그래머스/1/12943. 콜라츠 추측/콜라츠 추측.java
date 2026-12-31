class Solution {
    public int solution(int num) {
        int answer = 0;
        
        int count = 500;
        
        long collatzNum = num;
        
        if (num == 1) {
            return 0;
        }
        
        while(count > 0) {
            
            if (collatzNum % 2 == 0) {
                collatzNum /= 2;
            } else if (collatzNum % 2 != 0) {
                collatzNum = collatzNum * 3 + 1;
            }
            
            answer++;
            count--;
            
            if (collatzNum == 1) {
                break;
            } else if (count == 0) {
                answer = -1;
            }
        }
        
        return answer;
    }
}