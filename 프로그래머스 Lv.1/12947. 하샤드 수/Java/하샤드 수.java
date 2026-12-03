class Solution {
    public boolean solution(int x) {
        int x_copy = x;
        int y = 0;
        while(x_copy > 0){
            y += x_copy%10;
            x_copy /= 10;
        }
        boolean answer = x%y==0;
        return answer;
    }
}