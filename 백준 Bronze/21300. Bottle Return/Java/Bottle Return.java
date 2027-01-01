import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
        int result = 0;
        for(int i=0; i<6; i++){
            result += 5*Integer.parseInt(st.nextToken());
        }
        System.out.println(result);
    }
}
