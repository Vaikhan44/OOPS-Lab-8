package vowelConsonants;
import java.util.Scanner;
public class VowelPosition {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter a line of text: ");
            String text = sc.nextLine().toLowerCase();

            System.out.println("Vowels and their positions:");

            for (int i = 0; i < text.length(); i++) {
                char ch = text.charAt(i);

                if ("aeiou".indexOf(ch) != -1) {
                    System.out.println(ch + " at position " + i);
                }
            }

        } catch (Exception e) {
            System.out.println("Error processing input.");
        }

        sc.close();
    }
}