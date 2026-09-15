class Solution {
    public int[] solution(long n) {
        String n_str = n + "";
        int[] answer = new int[n_str.length()];
        for(int i = n_str.length() - 1; i>=0; i--){
            answer[(n_str.length() - 1) - i] = n_str.charAt(i) - '0';
        }
        
        
        return answer;
    }
}