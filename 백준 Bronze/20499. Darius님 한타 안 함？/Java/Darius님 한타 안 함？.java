import java.util.*;
import java.io.*;

public class Main{
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String[] score = br.readLine().split("/");
        int[] KDA = new int[3];
        for(int i=0; i<3; i++){
            KDA[i] = Integer.parseInt(score[i]);
        }
        
        if((KDA[1] == 0) || (KDA[0] + KDA[2] < KDA[1])){
            System.out.println("hasu");
        }
        else{
            System.out.println("gosu");
        }
    }
}