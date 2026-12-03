import java.util.*;
import java.io.*;

public class Main{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        List<String> titles = new ArrayList<>();
        List<String> musics = new ArrayList<>();
        StringBuilder sb;
        while(N --> 0){
            st = new StringTokenizer(br.readLine());
            sb = new StringBuilder();
            st.nextToken(); //필요없는 값
            titles.add(st.nextToken());
            sb.append(st.nextToken())
              .append(st.nextToken())
              .append(st.nextToken());
            musics.add(sb.toString());
        }
        
        while(M --> 0){
            st = new StringTokenizer(br.readLine());
            sb = new StringBuilder();
            sb.append(st.nextToken())
              .append(st.nextToken())
              .append(st.nextToken());
            String quiz = sb.toString();
            int index = musics.indexOf(quiz);
            if(index > -1){
                if(Collections.frequency(musics, quiz) > 1){
                    System.out.println('?');
                }
                else{
                    System.out.println(titles.get(index));
                }
            }
            else{
                System.out.println('!');
            }
        }
    }
}