import java.util.*;
import java.io.*;

public class Main{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int X = Integer.parseInt(st.nextToken());
        
        st = new StringTokenizer(br.readLine());
        int[] days = new int[N];
        for(int i=0; i<N; i++){
            days[i] = Integer.parseInt(st.nextToken());
        }
        
        int index = 0;
        int min = Integer.MAX_VALUE;
        for(int i=0; i<N-1; i++){
            if(days[i]+days[i+1] < min){
                index = i;
                min = days[i]+days[i+1];
            }
        }
        
        System.out.println(((long)days[index]*X)+((long)days[index+1]*X));
    }
}