import java.util.Scanner;
import java.lang.*;
public class removeduplicateword {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String str = sc.nextLine();

        String[] words = str.split(" ");

        for (int i = 0; i < words.length; i++) {

            boolean duplicate = false;

            for (int j = 0; j < i; j++) {
                if (words[i].equals(words[j])) {
                    duplicate = true;
                    break;
                }
            }

            if (!duplicate) {
                System.out.print(words[i] + " ");
            }
        }
    }
}