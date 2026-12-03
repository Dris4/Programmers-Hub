import java.util.*;
import java.io.*;

public class Main{
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        
        //경우1
        int result1 = N - (N * 22/100);
        
        //경우2
        int reward80 = N * 8/10;
        int reward20 = N - reward80;
        int result2 = reward80 + reward20 - (reward20*22/100);
        
        System.out.println(result1 + " " + result2);
    }
}