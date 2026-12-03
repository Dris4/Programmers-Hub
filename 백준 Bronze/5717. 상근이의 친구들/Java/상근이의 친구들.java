import java.util.*;
import java.io.*;

public class Main{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int M;
        int F;
        StringTokenizer st;
        
        while(true){
            st = new StringTokenizer(br.readLine());
            M = Integer.parseInt(st.nextToken());
            F = Integer.parseInt(st.nextToken());
            if(M == 0 || F == 0){return;}
            System.out.println(M+F);
        }
    }
}