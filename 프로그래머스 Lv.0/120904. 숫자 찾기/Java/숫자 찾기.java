class Solution {
    public int solution(int num, int k) {
        int answer = 1;
        String s = num+"";
        for(char c : s.toCharArray()){
            if((int)(c-'0') == k){
                return answer;
            }
            answer++;
        }
        return -1;
    }
}