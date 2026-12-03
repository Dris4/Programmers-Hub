//조건
//공백일 때 count 초기화(문제에서 "하나 이상의 공백문자" 라고 했음)
//특수문자인 경우: 단어 내의 특수문자는 없다고 가정하고 짝홀을 계산하는 건지 특수문자도 포함해서 짝홀을 계산하는 건지 잘 모르겠으나 일단 전자를 택함

class Solution {
    public String solution(String s) {
        s = s.toLowerCase();
        char[] s_arr = s.toCharArray();
        int count = 0;
        
        for(int i=0; i<s_arr.length; i++){
            if(s_arr[i] == 32){
                count = 0;
                continue;
            }
            
            if(!Character.isLetter(s_arr[i])){
                continue;
            }
            
            if(count%2==0){
                s_arr[i] = (char)(s_arr[i]-32);
            }
            
            count++;
        }
        return String.valueOf(s_arr);
    }
}