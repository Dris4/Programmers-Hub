import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int result = 0;
        
        for(int i = N; i > 0; i--){
            int j = i;
            int add = i;
            
            while (j > 0) {
                int digit = j % 10;
                add += digit;
                j /= 10;
            }

            if(add == N){
                result = i;
            }
        }
        
        System.out.println(result);
    }
}