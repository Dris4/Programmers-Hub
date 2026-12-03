import java.util.*;
import java.io.*;

public class Main{
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        int T = Integer.parseInt(br.readLine());

        for(int i=0; i<T; i++){
            String s = br.readLine();
            int a = 0;
            int b = 0;
            for(int j=0; j<s.length(); j++){
                if(s.charAt(j) == 'a'){ a++; }
                else{ b++; }
            }
            sb.append(a>b?b:a).append("\n");
        }
        System.out.println(sb);
    }
}