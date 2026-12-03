class Solution {
    public int solution(int n) {
        int answer = 1;
        int f = 1;
        while(true){
            f *= answer;
            if(f == n){
                break;
            }
            else if(f > n){
                answer--;
                break;
            }
            else{
                answer++;
            }
        }
        return answer;
    }
}