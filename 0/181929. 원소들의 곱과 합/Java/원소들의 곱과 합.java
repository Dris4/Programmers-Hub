class Solution {
    public int solution(int[] num_list) {
        int a = 1;
        for(int n : num_list){
            a *= n;
        }
        
        int b = 0;
        for(int n : num_list){
            b += n;
        }
        b = (int)Math.pow(b, 2);
        
        int answer = a<b?1:0;
        return answer;
    }
}