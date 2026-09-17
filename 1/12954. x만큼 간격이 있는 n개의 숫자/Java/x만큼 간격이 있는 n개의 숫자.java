class Solution {
    public long[] solution(int x, int n) {
        long[] x_arr = new long[n];
        for(int i=0; i<n; i++){
            x_arr[i] = x*(long)(i+1);
        }
        return x_arr;
    }
}