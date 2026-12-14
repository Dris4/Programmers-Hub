import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int time = Integer.parseInt(br.readLine())
            	  +Integer.parseInt(br.readLine())
            	  +Integer.parseInt(br.readLine())
            	  +Integer.parseInt(br.readLine());
        System.out.println(time+300<=1800?"Yes":"No");
    }
}
