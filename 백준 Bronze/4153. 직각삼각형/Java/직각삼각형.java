import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        int[] arr;
        while(true){
            st = new StringTokenizer(br.readLine());
            arr = new int[]{
                Integer.parseInt(st.nextToken()), 
                Integer.parseInt(st.nextToken()), 
                Integer.parseInt(st.nextToken())
            };
			if(arr[0] == 0){break;}
            
            Arrays.sort(arr);
            if(arr[2]*arr[2] == arr[0]*arr[0] + arr[1]*arr[1]){
                System.out.println("right");
            }
            else{
                System.out.println("wrong");
            }
        }
    }
}
