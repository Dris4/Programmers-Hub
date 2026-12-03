import java.util.*;
import java.io.*;

public class Main{
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String possible = br.readLine();
        String doctor = br.readLine();
        System.out.println(possible.length() >= doctor.length() ? "go" : "no");
    }
}