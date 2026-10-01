class Solution {
    public int solution(int[] numbers) {
        
        boolean[] isHere = new boolean[10];
        for(int n : numbers){
            isHere[n] = true;
        }
        
        int answer = 0;
        for(int i=0; i<=9; i++){
            if(!isHere[i]){
                answer += i;
            }
        }
        
        return answer;
    }
}