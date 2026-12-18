import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
		String result = N>=620?"Red":
            			N>=590?"Orange":
            			N>=570?"Yellow":
            			N>=495?"Green":
            			N>=450?"Blue":
            			N>=425?"Indigo":
            			"Violet";
        System.out.println(result);
    }
}
