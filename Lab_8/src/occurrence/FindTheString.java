package occurrence;
import java.util.Scanner;
public class FindTheString {
	public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter a line of text: ");
            String text = sc.nextLine();

            // Case insensitive search
            String lower = text.toLowerCase();

            int first = lower.indexOf("the");
            int last = lower.lastIndexOf("the");

            if (first == -1) {
                System.out.println("'the' is not found in the text.");
            }
            else if (first == last) {
                System.out.println("Only one occurrence found at position: " + first);
            }
            else {
                String result = text.substring(first + 3, last);

                System.out.println("First occurrence at: " + first);
                System.out.println("Last occurrence at: " + last);
                System.out.println("Text between them: " + result);
            }

        } catch (Exception e) {
            System.out.println("Error occurred.");
        }

        sc.close();
    }
}