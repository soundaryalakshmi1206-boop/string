import java.util.Arrays;
import java.util.Scanner;

public class anagram {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String s1 = sc.nextLine();
        String s2 = sc.nextLine();

        // Step 1: length check
        if (s1.length() != s2.length()) {
            System.out.println("Not Anagram");
            return;
        }

        // Step 2: convert to char array
        char[] arr1 = s1.toCharArray();
        char[] arr2 = s2.toCharArray();

        // Step 3: sort both arrays
        Arrays.sort(arr1);
        Arrays.sort(arr2);

        // Step 4: compare
        if (Arrays.equals(arr1, arr2)) {
            System.out.println("Anagram");
        } else {
            System.out.println("Not Anagram");
        }
    }
}