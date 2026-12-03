import java.util.*;

class Solution {
    public String solution(String my_string, String overwrite_string, int s) {
        return new StringBuilder().append(my_string.substring(0, s))
                                  .append(overwrite_string)
                                  .append(my_string.substring(s+overwrite_string.length()))
                                  .toString();
    }
}