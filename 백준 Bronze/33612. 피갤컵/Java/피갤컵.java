import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
		System.out.println(N==1?"2024 8":N==2?"2025 3":N==3?"2025 10":N==4?"2026 5":"2026 12");
    }
}
