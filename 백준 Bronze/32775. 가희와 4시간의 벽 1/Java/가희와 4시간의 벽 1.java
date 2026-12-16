import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int Sab = Integer.parseInt(br.readLine());
        int Fab = Integer.parseInt(br.readLine());
        //Sab = 고속철도 소요시간, Fab = 항공 소요시간
        System.out.println(Sab<=Fab?"high speed rail":"flight");

    }
}
