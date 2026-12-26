import java.util.*;
import java.io.*;

class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int x = Integer.parseInt(st.nextToken());
        int y = Integer.parseInt(st.nextToken());
        
        StringBuilder sb = new StringBuilder();
        for(int yy=0; yy<y; yy++){
            for(int xx=0; xx<x; xx++){
                sb.append('*');
            }
            sb.append('\n');
        }
        System.out.println(sb.toString());
    }
}