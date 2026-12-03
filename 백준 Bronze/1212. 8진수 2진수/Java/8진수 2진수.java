import java.util.*;
import java.io.*;
import java.math.*;

public class Main {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String oct = br.readLine();
        String bin = OctToBin(oct);

        if(oct.equals("0")){
            System.out.println(0);
        }
        else{
            System.out.println(bin);
        }
    }

    public static String OctToBin(String octal){
        String[] binFir = {"0", "1", "10", "11", "100", "101", "110", "111"};
        String[] binArr = {"000", "001", "010", "011", "100", "101", "110", "111"};
        StringBuilder sb = new StringBuilder();
        for(int i=0; i<octal.length(); i++){
            int n = octal.charAt(i) - '0';
            if(i==0){
                sb.append(binFir[n]);
            }
            else{
                sb.append(binArr[n]);
            }
        }
        return sb.toString();
    }
}