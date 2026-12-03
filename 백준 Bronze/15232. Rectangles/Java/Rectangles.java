import java.util.*;
import java.io.*;
class Main{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int R = Integer.parseInt(br.readLine());
        int C = Integer.parseInt(br.readLine());
        
        StringBuilder sb = new StringBuilder();
        for(int j=0; j<R; j++){
            for(int i=0; i<C; i++){
                sb.append('*');
            }
            sb.append("\n");
        }
        
        System.out.println(sb);
    }
}