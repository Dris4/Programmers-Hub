import java.util.*;
import java.io.*;

public class Main{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        boolean[] found;
        while(true){
            String str = br.readLine();
            if(str.equals("#")){
                break;
            }
            
            found = new boolean[26];
            for(int i=0; i<str.length(); i++){
                int c = (int)str.charAt(i);
                
                //대문자 65~90, 소문자 97~122
                if((c-65)>=0 && (c-65)<=25){
                    found[c-65] = true;
                }
                else if((c-97)>=0 && (c-97)<=25){
                    found[c-97] = true;
                }
            }
            
            int result = 0;
            for(boolean f : found){
                if(f){
                    result++;
                }
            }
            sb.append(result).append('\n');
        }
        System.out.println(sb);
    }
}