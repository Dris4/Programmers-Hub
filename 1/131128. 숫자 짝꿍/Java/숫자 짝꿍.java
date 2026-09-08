class Solution {
    public String solution(String X, String Y) {
        int[] arrX = new int[10];
        int[] arrY = new int[10];
        
        for(int i=0; i<X.length(); i++){
            int n = (int)(X.charAt(i) - '0');
            arrX[n]++;
        }
        for(int i=0; i<Y.length(); i++){
            int n = (int)(Y.charAt(i) - '0');
            arrY[n]++;
        }
        
        StringBuilder sb = new StringBuilder();
        for(int i=9; i>=0; i--){
            for(int j=0; j<Math.min(arrX[i], arrY[i]); j++){
                sb.append(i);
            }
        }
        String answer = sb.toString();
        
        if(answer.equals("")){
            return "-1";
        }
        else if(answer.charAt(0) == '0'){
            return "0";
        }
        
        return answer;
    }
}