class Solution {
    public int solution(int[] arr1, int[] arr2) {
        if(arr1.length != arr2.length){
            return arr1.length>arr2.length?1:-1;
        }
        
        int A = 0;
        int B = 0;
        for(int i=0; i<arr1.length; i++){
            A += arr1[i];
        }
        for(int i=0; i<arr2.length; i++){
            B += arr2[i];
        }
        return A>B?1:A==B?0:-1;
    }
}