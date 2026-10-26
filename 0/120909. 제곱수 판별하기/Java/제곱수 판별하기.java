class Solution {
    public int solution(int n) {
        for(int i=2; i<=1000; i++){
            if((int)Math.pow(i,2) == n){
                return 1;
            }
        }
        return 2;
    }
}