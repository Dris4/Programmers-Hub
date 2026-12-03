import java.util.*;
import java.io.*;

public class Main{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        StringBuilder sb = new StringBuilder();
        while(N --> 0){
            int k = Integer.parseInt(br.readLine()) - 1;
            int result = 1;
            while(k --> 0){
                result = result*2 + 1;
            }
            sb.append(result).append('\n');
        }
        System.out.println(sb);
    }
}