import java.util.*;
import java.io.*;

public class Main{
    static String[] trash = {"i", "pa", "te", "ni", "niti", "a", "ali", "nego", "no", "ili"};
    
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        StringBuilder sb = new StringBuilder();
        String s;
        boolean isFirst = true;
        while(st.hasMoreTokens()){
            s = st.nextToken();
            if(!isFirst && checkTrash(s)){ continue; }
            isFirst = false;
            sb.append(Character.toUpperCase(s.charAt(0)));
        }
        System.out.println(sb);
    }
    
    public static boolean checkTrash(String s){
        for(String t : trash){
            if(s.equals(t)){
                return true;
            }
        }
        return false;
    }
}