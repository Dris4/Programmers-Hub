import java.util.*;
import java.io.*;

public class Main{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        int[] stack = new int[N];
        StringBuilder sb = new StringBuilder();
        StringTokenizer st;
        int top = -1;
        while(N --> 0){
            st = new StringTokenizer(br.readLine());
            String command = st.nextToken();
            if(command.equals("push")){
                stack[++top] = Integer.parseInt(st.nextToken());
            }
            else if(command.equals("pop")){
                if(top == -1){
                    sb.append(-1).append('\n');
                }
                else{
                    sb.append(stack[top--]).append('\n');
                }
            }
            else if(command.equals("size")){
                sb.append(top+1).append('\n');
            }
            else if(command.equals("empty")){
                sb.append(top>-1 ? 0 : 1).append('\n');
            }
            else if(command.equals("top")){
                if(top == -1){
                    sb.append(-1).append('\n');
                }
                else{
                    sb.append(stack[top]).append('\n');
                }
            }
        }
        System.out.println(sb);
    }
}