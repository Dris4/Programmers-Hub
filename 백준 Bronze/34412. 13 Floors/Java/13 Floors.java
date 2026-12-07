import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int F = Integer.parseInt(br.readLine());
        if(F <= 12){
            System.out.println(F);
            return;
        }
        else{
            System.out.println(F + 1);
            return;
        }
    }
}
