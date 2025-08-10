import java.util.*;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Problem8 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String username = in.nextLine();

        Set<Character> distinctChars = new HashSet<>();
        for (char c : username.toCharArray()) {
            distinctChars.add(c);
        }

        if (distinctChars.size() % 2 == 0) {
            System.out.println("CHAT WITH HER!");
        } else {
            System.out.println("IGNORE HIM!");
        }
    }
}
