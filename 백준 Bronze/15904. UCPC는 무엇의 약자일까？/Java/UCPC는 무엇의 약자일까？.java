import java.util.*;
import java.io.*;

public class Main{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String title = br.readLine();
        StringBuilder sb = new StringBuilder();
        for(int i=0; i<title.length(); i++){
            char c = title.charAt(i);
            if(c>=65 && c<=90){
                sb.append(c);
            }
        }
        title = sb.toString();
        char[] UCPC = {'U', 'C', 'P', 'C'};
        int index = 0;
        int found = 0;
        for(char c : UCPC){
            for(int i=index; i<title.length(); i++){
                if(title.charAt(i) == c){
                    index = i;
                    found++;
                    break;
                }
            }
        }
        
        if(found == 4){
            System.out.println("I love UCPC");
        }
        else{
            System.out.println("I hate UCPC");
        }
    }
}