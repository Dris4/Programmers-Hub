import java.util.*;
import java.io.*;

public class Main{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String original = "SciComLove";
        String changed = br.readLine();
        
        int result = 0;
        for(int i = 0; i<10; i++){
            if(original.charAt(i) != changed.charAt(i)){
                result++;
            }
        }
        
        System.out.println(result);
    }
}