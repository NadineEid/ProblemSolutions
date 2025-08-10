import java.util.Scanner;

public class Problem9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();

        int upperCount = 0;
        int lowerCount = 0;

        // عد الحروف الكبيرة والصغيرة
        for (char c : s.toCharArray()) {
            if (Character.isUpperCase(c)) {
                upperCount++;
            } else {
                lowerCount++;
            }
        }

        // لو الحروف الكبيرة أكتر من الصغيرة
        if (upperCount > lowerCount) {
            System.out.println(s.toUpperCase());
        } else {
            // لو الحروف الصغيرة أكتر أو متساويين
            System.out.println(s.toLowerCase());
        }

        sc.close();
    }
}
