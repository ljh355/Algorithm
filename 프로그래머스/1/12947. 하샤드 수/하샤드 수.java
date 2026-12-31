class Solution {
    public boolean solution(int x) {
        boolean answer = true;
        
        int sum = 0;
        int y = x;
        
        // 1. 각 자리수에 있는 숫자를 다 더한다.
        while (y > 0) {
            sum += y % 10;
            y /= 10;
        }

        // 2. 그 숫자를 가지고 x와 나누고, 0이 되면 하샤드 수(true)
        if (x % sum != 0) {
            answer = false;
        }
        
        return answer;
    }
}