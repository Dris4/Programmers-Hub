import java.util.*;
import java.text.SimpleDateFormat;

class Main {
    public static void main(String[] args) {
        Date date = new Date();
        SimpleDateFormat dateFormat = new SimpleDateFormat("YYYY-MM-DD");
        System.out.println(dateFormat.format(date));
    }
}