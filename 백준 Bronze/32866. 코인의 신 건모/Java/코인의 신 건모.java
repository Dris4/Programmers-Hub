import java.util.*;
import java.io.*;

public class Main{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        int X = Integer.parseInt(br.readLine());
        double remain = (double)N - ((double)N*X/100);
        double result = ((double)N - remain) * (100/remain);
        System.out.println(String.format("%.6f", result));
    }
}