import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        int[] answer = new int[N];
		int[] op = new int[3];
        while(M -- > 0){
            st = new StringTokenizer(br.readLine());
            op[0] = Integer.parseInt(st.nextToken());
            op[1] = Integer.parseInt(st.nextToken());
            op[2] = Integer.parseInt(st.nextToken());

            for(int i=op[0]-1; i<=op[1]-1; i++){
                answer[i] = op[2];
            }
        }

        for(int n : answer){
            System.out.print(n + " ");
        }
	}
}