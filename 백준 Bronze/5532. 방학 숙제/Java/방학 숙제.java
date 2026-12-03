import java.util.*;
import java.io.*;

public class Main{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int[] data = new int[5];
        for(int i=0; i<5; i++){
            data[i] = Integer.parseInt(br.readLine());
        }
        int study = 0;
        for(int j=0; j<data[0]; j++){
            if(data[1] > 0 || data[2] > 0){
                if(data[1] > 0){
                    data[1] -= data[3];
                }
                if(data[2] > 0){
                    data[2] -= data[4];
                }
                study++;
            }
        }
        System.out.println(data[0]-study);
    }
}