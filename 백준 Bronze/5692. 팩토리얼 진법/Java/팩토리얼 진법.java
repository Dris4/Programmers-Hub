import java.util.*;
import java.io.*;

public class Main{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        while(true){
            String num = br.readLine();
            if(num.equals("0")){
                System.out.println(sb);
                return;
            }
            
            int result = 0;
            int f = 1;
            for(int i = num.length()-1; i>=0; i--){
                int n = num.charAt(i) - '0';
                n *= factorial(f++);
                result += n;
            }
            
            sb.append(result).append('\n');
        }
    }
    
    public static int factorial(int n){
        if(n == 0){
            return 1;
        }
        return n * factorial(n-1);
    }
}