import java.util.*;

class Solution {
    public String solution(String my_string, int k) {
        return new StringBuilder().repeat(my_string, k).toString();
    }
}