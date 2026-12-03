import java.util.*;
import java.io.*;

public class Main{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String name = br.readLine();
        name = name.equals("NLCS") ? "North London Collegiate School":
        name.equals("BHA") ? "Branksome Hall Asia":
        name.equals("KIS") ? "Korea International School":
        name.equals("SJA") ? "St. Johnsbury Academy" : "";
        
        System.out.println(name);
    }
}