import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		int N;
        while((N = Integer.parseInt(br.readLine()))!=0){
            int answer = 0;
            for(int i=1; i<=N; i++){
                answer += i;
            }
            System.out.println(answer);
        }
    }
}
