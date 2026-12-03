import java.util.*;
import java.io.*;
class Main{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String s = "-";
        while(!s.equals("end")){
            s = br.readLine();
            if(s.equals("animal")){
                System.out.println("Panthera tigris");
            }
            else if(s.equals("flower")){
                System.out.println("Forsythia koreana");
            }
            else if(s.equals("tree")){
                System.out.println("Pinus densiflora");
            }
        }
    }
}