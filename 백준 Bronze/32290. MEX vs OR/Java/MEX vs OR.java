import java.util.*;
import java.io.*;

public class Main{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int l = Integer.parseInt(st.nextToken()); //처음
        int r = Integer.parseInt(st.nextToken()); //끝
        int x = Integer.parseInt(st.nextToken()); //합연산할 거
        
        int index = 0;
        int[] mexlist = new int[r-l+1];
        for(int i=l; i<=r; i++){
            mexlist[index++] = (i | x);
        }
        
        int found = 0;
        for(int j : mexlist){
            if(found == j){
                found++;
            }
            else{
                System.out.println(found);
                return;
            }
        }
        System.out.println(found);
    }
}