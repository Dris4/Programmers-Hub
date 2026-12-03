import java.util.*;
import java.io.*;

public class Main{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        long n = Long.parseLong(br.readLine());
        
        //8로 나눠 떨어지면 검지 
        n = n%8; //0~7
        if(n == 0){
            System.out.println(2);
        }
        else if(n <= 5){
            System.out.println(n);
        }
        else if(n == 6){
            System.out.println(4);
        }
        else{
            System.out.println(3);
        }
    }
}