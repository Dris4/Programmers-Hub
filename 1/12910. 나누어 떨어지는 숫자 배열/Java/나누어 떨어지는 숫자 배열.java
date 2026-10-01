import java.util.*;

class Solution {
    public int[] solution(int[] arr, int divisor) {
        List<Integer> answerList = new ArrayList<>();
        for(int a : arr){
            if(a%divisor == 0){
                answerList.add(a);
            }
        }
        
        if(answerList.size() == 0){
            return new int[] {-1};
        }
        
        Collections.sort(answerList);
        
        int[] answer = new int[answerList.size()];
        for(int i=0; i<answerList.size(); i++){
            answer[i] = answerList.get(i);
        }
        
        return answer;
    }
}