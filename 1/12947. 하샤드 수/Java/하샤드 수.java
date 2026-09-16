class Solution {
    public boolean solution(int x) {
        String x_str = x + "";
        int y = 0;
        for(int i=0; i<x_str.length(); i++){
            y += x_str.charAt(i) - '0';
        }
        boolean answer = x%y==0;
        return answer;
    }
}