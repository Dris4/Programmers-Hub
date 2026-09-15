import java.util.Stack;

class Solution {
    boolean solution(String s) {
        Stack<Character> c_stack = new Stack<>();
        
        for(int i=0; i<s.length(); i++){
            char s_c = s.charAt(i);
            
            if(s_c == '('){
                c_stack.push('(');
            }
            else if(s_c == ')'){
                if(c_stack.empty()){
                    return false;
                }
                else{
                    c_stack.pop();
                }
            }
            else{
                return false;
            }
        }
        
        if(!c_stack.empty()){
            return false;
        }
        return true;
    }
}