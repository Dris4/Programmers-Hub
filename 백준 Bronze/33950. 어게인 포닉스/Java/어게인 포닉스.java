import java.util.*;
import java.io.*;

public class Main{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        int T = Integer.parseInt(br.readLine());
        while(T --> 0){
            String s = br.readLine();
            sb.append(s.replaceAll("PO", "PHO")).append('\n');
        }
        System.out.println(sb);
    }
}