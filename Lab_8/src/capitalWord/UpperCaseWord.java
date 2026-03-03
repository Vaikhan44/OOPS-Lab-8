package capitalWord;
import java.util.*;
public class UpperCaseWord {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter a sentence: ");
            String text = sc.nextLine();

            String[] words = text.split(" ");
            StringBuilder result = new StringBuilder();

            for (String word : words) {
                if (word.length() > 0) {
                    result.append(Character.toUpperCase(word.charAt(0)))
                          .append(word.substring(1))
                          .append(" ");
                }
            }

            System.out.println("Result: " + result.toString().trim());

        } catch (Exception e) {
            System.out.println("Error processing sentence.");
        }

        sc.close();
    }
}