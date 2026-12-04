import java.util.*;

class Solution {
    public String solution(String rsp) {
        StringBuilder sb = new StringBuilder();
        for(int i=0; i<rsp.length(); i++){
            int hand = (int)(rsp.charAt(i) - '0');
            if(hand == 0){
                sb.append(5);
            }
            else if(hand == 2){
                sb.append(0);
            }
            else if(hand == 5){
                sb.append(2);
            }
        }
        return sb.toString();
    }
}