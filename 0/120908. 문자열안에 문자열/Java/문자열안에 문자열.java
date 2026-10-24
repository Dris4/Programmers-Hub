class Solution {
    public int solution(String str1, String str2) {
        for(int i=0; i<str1.length(); i++){
            if(find(str1, str2, i, 0)){
                return 1;
            }
        }
        return 2;
    }
    
    public boolean find(String str1, String str2, int index, int count){
        if(index >= str1.length()){
            return false;
        }
                
        if(str1.charAt(index) == str2.charAt(count)){
            if(count == str2.length()-1){
                return true;
            }
            return find(str1, str2, index+1, count+1);
        }
        return false;
    }
}