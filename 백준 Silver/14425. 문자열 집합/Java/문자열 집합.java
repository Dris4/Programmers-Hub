import java.util.*;
import java.io.*;

public class Main{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        
        Set<String> strs = new HashSet<>();
        while(N --> 0){
            strs.add(br.readLine());
        }
        
        int count = 0;
        while(M --> 0){
            String s = br.readLine();
            if(strs.contains(s)){
                count++;
            }
        }
        
        System.out.println(count);
    }
}