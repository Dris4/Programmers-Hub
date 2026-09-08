class Solution {
    public int[] solution(int n, int s) {
        if(n > s){                  //s가 n보다 작을 때
            int[] nope = {-1};
            return nope;
        }
        
        int[] answer = new int[n];
        
        int base = s / n;
        int remainder = s % n;
        
        for (int i = 0; i < n; i++) {
            answer[i] = base;
        }
        
        for (int i = 0; i < remainder; i++) {
            answer[n - 1 - i]++;
        }
        
        return answer;
    }
}