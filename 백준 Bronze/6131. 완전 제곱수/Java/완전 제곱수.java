import java.util.*;
import java.io.*;

public class Main{
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        
        int count = 0;
        for(int a=1; a<=500; a++){
            for(int b=1; b<=500; b++){
                if(a*a == b*b + N){
                    count++;
                }
            }
        }
        System.out.println(count);
    }
}