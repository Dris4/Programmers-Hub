import java.util.*;
import java.io.*;

public class Main{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        long x = Long.parseLong(br.readLine());
        x = x%3;
        
        String uos = "SUO";
        System.out.println(uos.charAt((int)x));
    }
}