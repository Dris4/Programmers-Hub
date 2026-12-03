import java.util.*;
import java.io.*;

public class Main{
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int W = Integer.parseInt(st.nextToken());
        int H = Integer.parseInt(st.nextToken());
        int L = Integer.parseInt(st.nextToken());
        
        if(W < L || H < L){
            System.out.println(0);
            return;
        }
        
        int width = W/L;
        int height = H/L;
        int result = width * height;
        if(result > N){
            result = N;
        }
        System.out.println(result);
    }
}