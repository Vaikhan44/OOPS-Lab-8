package fileHandling;

import java.io.*;
import java.util.Scanner;
public class FileReplace {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            File file = new File("sdj.txt");

            // If file does not exist, create it
            if (!file.exists()) {
                file.createNewFile();
                System.out.println("File not found. New file 'sdj.txt' created.");
            }

            // Read file content
            BufferedReader br = new BufferedReader(new FileReader(file));
            StringBuilder content = new StringBuilder();
            String line;

            while ((line = br.readLine()) != null) {
                content.append(line.replace("his", "he")).append("\n");
            }
            br.close();

            // Write updated content back to file
            BufferedWriter bw = new BufferedWriter(new FileWriter(file));
            bw.write(content.toString());
            bw.close();

            System.out.println("Replacement completed successfully.");

        } catch (IOException e) {
            System.out.println("File handling error occurred.");
        }

        sc.close();
    }
}