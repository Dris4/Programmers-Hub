import java.util.*;

class Solution {
    public String solution(String my_string, String alp) {
        StringBuilder sb = new StringBuilder();
        for(char c : my_string.toCharArray()){
            if(c == alp.charAt(0)){
                c = (char)(c-32);
            }
            sb.append(c);
        }
        return sb.toString();
    }
}