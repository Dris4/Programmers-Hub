import java.util.*;
import java.io.*;

public class Main{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int A = Integer.parseInt(st.nextToken()); //피로도 증가
        int B = Integer.parseInt(st.nextToken()); //진행도
        int C = Integer.parseInt(st.nextToken()); //피로도 감소
        int M = Integer.parseInt(st.nextToken()); //최대 피로도
        
        int tired = 0;
        int work = 0;
        for(int t=0; t<24; t++){
            if(tired+A > M){
                if(tired-C < 0){
                    tired = 0;
                }
                else{
                    tired -= C;
                }
            }
            else{
                tired += A;
                work += B;
            }
        }
        System.out.println(work);
    }
}