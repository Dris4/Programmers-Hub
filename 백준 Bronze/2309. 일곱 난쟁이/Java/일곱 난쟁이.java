import java.util.*;
import java.io.*;

public class Main{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int[] dwarf = new int[9];
        int sum = 0;
        for(int i=0; i<9; i++){
            int n = Integer.parseInt(br.readLine());
            dwarf[i] = n;
            sum += n;
        }
        
        dwarf = foundLier(dwarf, sum);
        Arrays.sort(dwarf);
        
        StringBuilder sb = new StringBuilder();
        for(int i : dwarf){
            if(i!=0){
                sb.append(i).append('\n');
            }
        }
        System.out.println(sb);
    }
    
    public static int[] foundLier(int[] dwarf, int sum){
        for(int i=0; i<9; i++){
            for(int j=i+1; j<9; j++){
                if((sum - dwarf[i] - dwarf[j]) == 100){
                    dwarf[i] = 0;
                    dwarf[j] = 0;
                    return dwarf;
                }
            }
        }
        return dwarf;
    }
}