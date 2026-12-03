import java.util.Scanner;

class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int[] arr = new int[6];
        for (int i = 0; i < 6; i++) {
            arr[i] = sc.nextInt();
        }
        
        int x = 0;
        int y = 0;
        finding:
        for(x = -999; x<=999; x++){
            for(y = -999; y<=999; y++) {
                if(arr[0]*x + arr[1]*y == arr[2]
                        && arr[3]*x + arr[4]*y == arr[5]){
                    break finding;
                }
            }
        }

        System.out.println(x + " " + y);
    }
}