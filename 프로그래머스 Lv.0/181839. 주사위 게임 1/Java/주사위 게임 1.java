class Solution {
    public int solution(int a, int b) {
        boolean A = a%2!=0;
        boolean B = b%2!=0;
        if(A&&B){
            return a*a + b*b;
        }
        else if(A||B){
            return 2*(a+b);
        }
        else{
            return Math.max(a-b,b-a);
        }
    }
}