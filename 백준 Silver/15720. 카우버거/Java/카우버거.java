import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int B = Integer.parseInt(st.nextToken());
        int C = Integer.parseInt(st.nextToken());
        int D = Integer.parseInt(st.nextToken());

        Integer[] burgers = new Integer[B];
        Integer[] sides = new Integer[C];
        Integer[] drinks = new Integer[D];

        int totalBefore = 0;

        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < B; i++) {
            burgers[i] = Integer.parseInt(st.nextToken());
            totalBefore += burgers[i];
        }

        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < C; i++) {
            sides[i] = Integer.parseInt(st.nextToken());
            totalBefore += sides[i];
        }

        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < D; i++) {
            drinks[i] = Integer.parseInt(st.nextToken());
            totalBefore += drinks[i];
        }

        Arrays.sort(burgers, Collections.reverseOrder());
        Arrays.sort(sides, Collections.reverseOrder());
        Arrays.sort(drinks, Collections.reverseOrder());

        int setcount = Math.min(B, Math.min(C, D));
        int totalAfter = 0;

        for (int i = 0; i < B; i++) {
            if (i < setcount) totalAfter += (burgers[i] / 10) * 9;
            else totalAfter += burgers[i];
        }
        
        for (int i = 0; i < C; i++) {
            if (i < setcount) totalAfter += (sides[i] / 10) * 9;
            else totalAfter += sides[i];
        }
        
        for (int i = 0; i < D; i++) {
            if (i < setcount) totalAfter += (drinks[i] / 10) * 9;
            else totalAfter += drinks[i];
        }

        System.out.println(totalBefore);
        System.out.println(totalAfter);
    }
}