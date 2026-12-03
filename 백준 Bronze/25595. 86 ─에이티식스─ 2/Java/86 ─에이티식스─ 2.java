
import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());

        int[] stage = new int[N*N];
        StringTokenizer st;
        for(int i=0; i<N*N; i+=N){
            st = new StringTokenizer(br.readLine());
            for(int j=0; j<N; j++){
                stage[i+j] = Integer.parseInt(st.nextToken());
            }
        }

        int[] noujen = new int[2];
        for(int y=0; y<N; y++){
            for(int x=0; x<N; x++){
                if(stage[x + y*N] == 2){
                    noujen[0] = x;
                    noujen[1] = y;
                    break;
                }
            }
        }

        for(int y=0; y<N; y++){
            for(int x=0; x<N; x++){
                if(stage[x + y*N] == 1 && !iskillable(noujen[0], noujen[1], x, y)){
                    System.out.println("Kiriya");
                    return;
                }
            }
        }
        System.out.println("Lena");
    }

    public static boolean iskillable(int nx, int ny, int rx, int ry){
        //레기온 위치
        while(rx !=0 && ry !=0){
            rx--;
            ry--;
        }
        if(rx == 0 && ry != 0){
            while(ry > 1){
                ry -= 2;
            }
        }
        else if(rx != 0 && ry == 0){
            while(rx > 1){
                rx -= 2;
            }
        }

        //노우진 위치
        while(nx !=0 && ny !=0){
            nx--;
            ny--;
        }
        if(nx == 0 && ny != 0){
            while(ny > 1){
                ny -= 2;
            }
        }
        else if(nx != 0 && ny == 0){
            while(nx > 1){
                nx -= 2;
            }
        }

        if(nx+ny == rx+ry){
            return false;
        }
        else{
            return true;
        }
    }
}
