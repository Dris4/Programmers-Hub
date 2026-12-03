import java.util.*;
import java.io.*;

public class Main {
    static int[][] adj;
    static boolean[] visited;
    static int count = 0;
    static int N, M;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        N = Integer.parseInt(br.readLine()); 
        M = Integer.parseInt(br.readLine()); 

        adj = new int[N + 1][N + 1];
        visited = new boolean[N + 1];
        for (int i = 0; i < M; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());
            adj[a][b] = adj[b][a] = 1;
        }
        
        DFS(1);
        System.out.println(count - 1);
    }

    public static void DFS(int n) {
        visited[n] = true;
        count++;
        for (int i = 1; i <= N; i++) {
            if (adj[n][i] == 1 && !visited[i]) {
                DFS(i);
            }
        }
    }
}