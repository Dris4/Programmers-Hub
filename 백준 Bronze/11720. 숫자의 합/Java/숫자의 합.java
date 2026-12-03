import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        String num = br.readLine();
        int result = 0;
        for(int i = 0; i < N; i++){
            result += num.charAt(i) - 48;
        }
        System.out.println(result);
    }
}