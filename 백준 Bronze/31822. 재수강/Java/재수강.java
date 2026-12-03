import java.util.*;
import java.io.*;

public class Main{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String retry = br.readLine().substring(0,5);
        int N = Integer.parseInt(br.readLine());
        int count = 0;
        while(N --> 0){
            String subject = br.readLine().substring(0,5);
            if(retry.equals(subject)){
                count++;
            }
        }
        System.out.println(count);
    }
}