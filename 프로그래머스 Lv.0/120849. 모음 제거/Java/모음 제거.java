import java.util.*;
class Solution {
    public String solution(String my_string) {
        return my_string.replaceAll("[aeiou]", "");
    }
    
    //더 쉬운 방법이 있었는 지 몰랐다
    public static String notusing(String my_string){
        StringBuilder sb = new StringBuilder();
        for(int i=0; i<my_string.length(); i++){
            char c = my_string.charAt(i);
            if(c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u'){
                continue;
            }
            sb.append(c);
        }
        return sb.toString();
    }
}