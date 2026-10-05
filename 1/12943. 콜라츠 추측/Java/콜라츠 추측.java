class Solution {
    public int solution(int num) {
        int answer = 0;
        long num_long = num;
        while(answer <= 500){
            if(num_long == 1){
                if(answer == 0){ return 0; }
                return answer;
            }
            
            if(num_long%2==0){ num_long /= 2; }
            else{ num_long = (num_long*3)+1; }
            answer++;
        }
        return -1;
    }
}