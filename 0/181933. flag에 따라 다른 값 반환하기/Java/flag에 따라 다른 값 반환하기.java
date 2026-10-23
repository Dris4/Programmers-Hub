class Solution {
    public int solution(int a, int b, boolean flag) {
        if (a < -1000 || b > 1000) throw new IllegalArgumentException("Out of range");
        return flag ? a+b : a-b;
    }
}