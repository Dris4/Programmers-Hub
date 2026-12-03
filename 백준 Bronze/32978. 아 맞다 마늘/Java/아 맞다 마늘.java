import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());

        Set<String> recipe = new HashSet<>();
        StringTokenizer st = new StringTokenizer(br.readLine());
        while(st.hasMoreTokens()){
            recipe.add(st.nextToken());
        }

        st = new StringTokenizer(br.readLine());
        while(st.hasMoreTokens()){
            recipe.remove(st.nextToken());
        }

        for(String s: recipe){
            System.out.println(s);
        }
    }
}