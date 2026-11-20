class Solution {
    public int[] solution(int[] num_list, int n) {
        int[] answer = new int[num_list.length%n == 0 ? num_list.length/n : (num_list.length/n)+1];
        int count = 0;
        int index = 1;
        answer[0] = num_list[0];
        for(int i=1; i<num_list.length; i++){
            count++;
            if(count == n){
                answer[index++] = num_list[i];
                count = 0;
            }
        }
        return answer;
    }
}