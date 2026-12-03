import java.util.*;

public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        long A = sc.nextInt();
        long B = sc.nextInt();
        thatThing(A, B);
    }

    public static void thatThing(long A, long B){
        System.out.println((A+B)*(A-B));
    }
}