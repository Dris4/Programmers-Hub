class Solution {
    public int solution(int n) {
        String n_str = n + "";
        int answer = 0;
        for(int i=0; i<n_str.length(); i++){
            answer += (int)(n_str.charAt(i) - '0');
        }
        return answer;
    }
}