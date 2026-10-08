import java.util.*;

class Solution {
    public String solution(String s) {
        s = s.toLowerCase();
        String answer = "";
        int count = 0;
        
        for(int i=0; i<s.length(); i++){
            char c = s.charAt(i);
            
            //공백일 때(문제에서 "하나 이상의 공백문자" 라고 했음)
            if(c == 32){
                count = 0;
                answer += c;
                continue;
            }
            
            //특수문자일 때(단어 내의 특수문자는 없다고 가정하고 짝홀을 계산하는 건지 특수문자도 포함해서 짝홀을 계산하는 건지 잘 모르겠으나 일단 전자를 택함)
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