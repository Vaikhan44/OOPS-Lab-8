package nameProcess;
import java.util.*;
public class NameProcessing {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] names = new String[10];

        try {
            System.out.println("Enter 10 names:");

            for (int i = 0; i < 10; i++) {
                names[i] = sc.nextLine();

                if (names[i].length() >= 3) {
                    names[i] = names[i].substring(3);
                } else {
                    names[i] = "";
                }
            }

            Arrays.sort(names);

            System.out.println("Processed & Sorted Names:");
            for (String name : names) {
                System.out.println(name);
            }

        } catch (Exception e) {
            System.out.println("Error processing names.");
        }

        sc.close();
    }
}