class Solution {
    public int solution(int n, String control) {
        for(char c : control.toCharArray()){
            n += c == 'w' ? 1   :
                 c == 's' ? -1  :
                 c == 'd' ? 10  :
                 c == 'a' ? -10 : 0;
        }
        return n;
    }
}