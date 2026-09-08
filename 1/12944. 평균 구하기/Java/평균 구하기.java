class Solution {
    public double solution(int[] arr) {
        int T = arr.length;
        int add = 0;
        for(int i=0; i<T; i++){
            add += arr[i];
        }
        
        double answer = (double)add / T;
        return answer;
    }
}