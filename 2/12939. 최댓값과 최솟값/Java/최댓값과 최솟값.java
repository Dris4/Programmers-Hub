import java.util.*;
import java.io.*;

class Solution {
    public String solution(String s) {
        String[] numbers = s.split(" ");
        
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        for(String n : numbers){
            int i = Integer.parseInt(n);
            if(max < i){ max = i; }
            if(min > i){ min = i; }
        }
        
        String answer = min + " " + max;
        return answer;
    }
}