class Solution {
    public int[] solution(long n) {
        String n_str = n + "";
        int n_length = n_str.length();
        int[] answer = new int[n_length];
        for(int i = n_length - 1; i>=0; i--){
            answer[(n_length - 1) - i] = n_str.charAt(i) - '0';
        }
        return answer;
    }
}