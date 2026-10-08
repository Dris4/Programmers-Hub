class Solution {
    boolean[] is_visited;
    
    public int solution(int n, int[][] computers) {
        is_visited = new boolean[n];
        int answer = 0;
        
        for(int y=0; y<n; y++){
            if(!is_visited[y]){
                answer++;
                DFS(y, computers);
            }
        }
        return answer;
    }
    
    
    public void DFS(int y, int[][] computers){
        is_visited[y] = true;
        
        for(int x=0; x<computers.length; x++){
            if(computers[y][x] == 1 && !is_visited[x]){
                DFS(x, computers);
            }   
        }
    }
    
    
    
}