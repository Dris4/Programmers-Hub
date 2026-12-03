import java.io.*;
import java.util.*;
 
public class Main {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int A = 0;
        int B = 0;
        int resp = 0;
        
        for(int a=1; a<=9; a++){
            System.out.println("? A " + a);
            resp = Integer.parseInt(br.readLine());
            if(resp == 1){
                resp = 0;
                A = a;
                break;
            }
        }
        
        for(int b=1; b<=9; b++){
            System.out.println("? B " + b);
            resp = Integer.parseInt(br.readLine());
            if(resp == 1){
                resp = 0;
                B = b;
                break;
            }
        }
            
        System.out.println("! " + (A + B));
    }
}