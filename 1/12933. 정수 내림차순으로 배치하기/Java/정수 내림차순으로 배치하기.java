import java.util.*;

class Solution {
    public long solution(long n) {
        String n_s = n + "";
        Integer[] n_arr = new Integer[n_s.length()];
        for(int i = 0; i < n_s.length(); i++){
            n_arr[i] = n_s.charAt(i) - '0';
        }
        
        Arrays.sort(n_arr, Collections.reverseOrder());
        
        n_s = "";
        for(int i = 0; i < n_arr.length; i++){
            n_s += n_arr[i];
        }
        
        long answer = Long.parseLong(n_s);
        return answer;
    }
}