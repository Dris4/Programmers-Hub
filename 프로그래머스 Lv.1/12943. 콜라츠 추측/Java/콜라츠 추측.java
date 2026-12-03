class Solution {
    public int solution(int num) {
        long num_long = num;
        for(int i=0; i<500; i++){
            if(num_long == 1){ return i; }
            
            if(num_long%2==0){ num_long /= 2; }
            else{ num_long = (num_long*3)+1; }
        }
        return -1;
    }
}