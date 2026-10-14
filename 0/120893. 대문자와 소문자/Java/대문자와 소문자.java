import java.util.*;

class Solution {
    public String solution(String my_string) {
        StringBuilder sb = new StringBuilder();
        
        for(int i=0; i<my_string.length(); i++){
            char c = my_string.charAt(i);
            if(65 <= c && c <= 90){
                sb.append((char)(c + 32));
            }
            else if(97 <= c && c <= 122){
                sb.append((char)(c - 32));
            }
            else{
                sb.append(c);
            }
        }
        return sb.toString();
    }
}