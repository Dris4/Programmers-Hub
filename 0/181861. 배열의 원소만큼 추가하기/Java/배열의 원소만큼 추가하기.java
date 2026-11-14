class Solution {
    public int[] solution(int[] arr) {
        int length = 0;
        for(int a : arr){
            length += a;
        }
        int[] answer = new int[length];
        
        int index = 0;
        int limit = 0;
        for(int a : arr){
            limit += a;
            for(; index<limit; index++){
                answer[index] = a;
            }
        }
        return answer;
    }
}