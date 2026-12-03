import java.util.*;
import java.io.*;

public class Main{
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        if(Math.pow(N, 2) <= 100000000){
            System.out.println("Accepted");
        }
        else{
            System.out.println("Time limit exceeded");
        }
    }
}