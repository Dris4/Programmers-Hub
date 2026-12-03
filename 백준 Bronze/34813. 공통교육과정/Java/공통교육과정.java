import java.util.*;
import java.io.*;

public class Main{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String str = br.readLine();
        String result = str.charAt(0) == 'F' ? "Foundation" :
                        str.charAt(0) == 'C' ? "Claves" :
                        str.charAt(0) == 'V' ? "Veritas" :
                        str.charAt(0) == 'E' ? "Exploration" : "";
        System.out.println(result);
    }
}