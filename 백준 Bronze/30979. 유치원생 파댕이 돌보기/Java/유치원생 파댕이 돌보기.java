import java.util.*;
import java.io.*;

public class Main{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int T = Integer.parseInt(br.readLine());
        int N = Integer.parseInt(br.readLine());
        int hour = 0;
        StringTokenizer st = new StringTokenizer(br.readLine());
        while(N --> 0){
            hour += Integer.parseInt(st.nextToken());
        }
        
        if(T <= hour){
            System.out.println("Padaeng_i Happy");
        }
        else{
            System.out.println("Padaeng_i Cry");
        }
    }
}