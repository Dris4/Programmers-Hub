class Solution {
    public int[] solution(int[] num_list, int n) {
        //인덱스를 for문 내부에서 처리
        int[] answer = new int[num_list.length%n == 0 ? num_list.length/n : (num_list.length/n)+1];
        for(int i=0; i<answer.length; i++){
            answer[i] = num_list[i*n];
        }
        return answer;
        
        //인덱스를 for문의 증감식에서 처리
        // int[] answer = new int[num_list.length%n == 0 ? num_list.length/n : (num_list.length/n)+1];
        // int index = 0;
        // for(int i=0; i<num_list.length; i+=n){
        //     answer[index++] = num_list[i];
        // }
        // return answer;
    }
}