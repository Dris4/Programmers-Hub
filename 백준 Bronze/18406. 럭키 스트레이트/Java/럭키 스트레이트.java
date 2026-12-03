import java.util.*;
import java.io.*;

public class Main{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String N = br.readLine();
        
        int a = 0;
        for(int i=0; i<N.length()/2; i++){
            a += (int)(N.charAt(i) - '0');
        }
        
        int b = 0;
        for(int i=N.length()/2; i<N.length(); i++){
            b += (int)(N.charAt(i) - '0');
        }
        
        if(a == b){
            System.out.println("LUCKY");
        }
        else{
            System.out.println("READY");
        }
    }
}