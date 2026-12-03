import java.util.*;
import java.io.*;

public class Main{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int A = Integer.parseInt(st.nextToken()); //엘범곡
        int I = Integer.parseInt(st.nextToken()); //저작권멜로디/엘범곡 올림
        
        //그냥 A*I 하면 틀림. I를 올림하기 전을 알아야 하는데 그걸 어떻게 알지?
        //테스트 해보니 그냥 A*(I-1) 하고 결과에 1 더하면 되던데, 이게 맞나? 원리가 뭐지?
        System.out.println((A*(I-1))+1);
    }
}