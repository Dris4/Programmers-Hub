class Solution {
    public long solution(long n) {
        double n_sqrt = Math.sqrt(n);
        if(n_sqrt%1==0){
            return (long)Math.pow(n_sqrt +1, 2);
        }
        else{
            return -1;
        }
    }
}