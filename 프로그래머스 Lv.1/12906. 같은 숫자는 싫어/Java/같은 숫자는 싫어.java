import java.util.*;

public class Solution {
    public int[] solution(int []arr) {
        int[] answer = new int[arr.length];
        int tmp = -1;
        int count = 0;
        
        for(int i=0; i<arr.length; i++){
            if(arr[i] == tmp){ continue; }
            answer[count++] = arr[i];
            tmp = arr[i];
        }
        
        return Arrays.copyOf(answer, count);
    }
}