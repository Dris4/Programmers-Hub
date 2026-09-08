class Solution {
    public long solution(int a, int b) {
        long answer = 0;
        
        //a가 b보다 클 때 서로 교환
        if(a > b){
            int c = a;
            a = b;
            b = c;
        }

        for(int i=a; i<=b; i++){
            answer += i;
        }
        
        return answer;
    }
}