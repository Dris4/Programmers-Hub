import java.util.*;

class Solution {
    public String solution(String s) {
        s = s.toLowerCase();
        String answer = "";
        int count = 0;
        
        for(int i=0; i<s.length(); i++){
            char c = s.charAt(i);
            
            //공백일 때
            if(c == 32){
                count = 0;
                answer += c;
                continue;
            }
            
            //특수문자일 때
            if(!((c>=65&&c<=90)||(c>=97&&c<=122))){
                answer += c;
                continue;
            }
            
            //알파벳일 때
            if(count%2==0){
                answer += (char)(c-32);
            }
            else{
                answer += c;
            }
            
            count++;
        }
        return answer;
    }
}