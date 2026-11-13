class Solution {
    public int solution(String str1, String str2) {
        return str2.matches(".*" + str1 + ".*") ? 1 : 0;
    }
}