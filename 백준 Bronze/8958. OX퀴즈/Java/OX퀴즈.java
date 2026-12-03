import java.util.*;
import java.io.*;

public class Main{
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        long N = Long.parseLong(br.readLine());
        while(N --> 0){
            String ox = br.readLine();
            int result = 0;
            int count = 0;
            for(int i=0; i<ox.length(); i++){
                if(ox.charAt(i) == 'O'){
                    count++;
                    result += count;
                }
                else{
                    count = 0;
                }
            }
            System.out.println(result);
        }
    }
}