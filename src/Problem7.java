import java.util.*;

public class Problem7 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        String s1 = in.nextLine().toLowerCase();
        String s2 = in.nextLine().toLowerCase();

        int cmp = s1.compareTo(s2);

        if (cmp < 0) {
            System.out.println("-1");
        } else if (cmp > 0) {
            System.out.println("1");
        } else {
            System.out.println("0");
        }
    }
}

