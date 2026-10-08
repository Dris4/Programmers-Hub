class Solution {
    public int solution(int[] numbers, int target) {
        int height = (int)Math.pow(2, numbers.length);
        int width = numbers.length;
        boolean[][] graph = new boolean[height][width];
        
        //초기화
        for (int y=0; y<height; y++) {
            for (int x=0; x<width; x++) {
                graph[y][x] = (y & (1 << (width - 1 - x))) != 0;
            }
        }
        
        //탐색
        int answer = 0;
        for(int y=0; y<height; y++){
            int result = 0;
            for(int x=0; x<width; x++){
                if(graph[y][x]){
                    result+=numbers[x];
                }
                else{
                    result-=numbers[x];
                }
            }
            if(result == target){
                answer++;
            }
        }
        return answer;
    }
}