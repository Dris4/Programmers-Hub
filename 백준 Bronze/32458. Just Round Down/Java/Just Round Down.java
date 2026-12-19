import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        Double x = Double.parseDouble(br.readLine());
		System.out.println((int)Math.floor(x));
    }
}
