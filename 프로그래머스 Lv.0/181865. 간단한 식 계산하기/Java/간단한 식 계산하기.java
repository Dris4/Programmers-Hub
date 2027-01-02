class Solution {
    public int solution(String binomial) {
        String[] biarr = binomial.split(" ");
        if(biarr[1].equals("+")){
            return Integer.parseInt(biarr[0])+Integer.parseInt(biarr[2]);
        }
        else if(biarr[1].equals("-")){
            return Integer.parseInt(biarr[0])-Integer.parseInt(biarr[2]);
        }
        else if(biarr[1].equals("*")){
            return Integer.parseInt(biarr[0])*Integer.parseInt(biarr[2]);
        }
        else{
            return -1;
        }
    }
}