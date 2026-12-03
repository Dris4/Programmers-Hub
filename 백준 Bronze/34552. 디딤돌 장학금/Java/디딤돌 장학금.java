import java.util.*;
import java.io.*;

public class Main{
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        int[] money = new int[11];
        for(int i=0; i<11; i++){
            money[i] = Integer.parseInt(st.nextToken());
        }
        
        int N = Integer.parseInt(br.readLine());
        
        int result = 0;
        for(int j=0; j<N; j++){
            st = new StringTokenizer(br.readLine());
            int B = Integer.parseInt(st.nextToken());
            double L = Double.parseDouble(st.nextToken());
            int S = Integer.parseInt(st.nextToken());
            
            if(S >= 17 && L >= 2.0){
                result += money[B];
            }
        }
        System.out.println(result);
    }
}