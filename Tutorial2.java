// Panodbhorn Kongsanguansuk
// 690755904
// "I wrote this code myself and did not use generative AI to produce any part of it."

import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.StringTokenizer;

public class Tutorial2 {
    // Make one static array for each column. The file has at most 100 lines
    static double[] col1 = new double[100];
    static double[] col2 = new double[100];
    static int count = 0; // how many rows we have stored

    // Step3: Linear search
    static int linearSearch(double[] arr, int count, double target) {
        for (int i = 0; i < count; i++) {
            if (arr[i] == target) {
                return i; // return the index of the first occurrence
            }
        }
        return -1; // not found
    }

    // Step 1: Read the file into static arrays.
    public static void main(String[] args) throws FileNotFoundException {
        // Open the file with Scanner
        File file = new File("data.csv");
        Scanner in = new Scanner(file);

        // Read the file line by line with hasNextLine() and nextLine()
        while (in.hasNextLine()) {
            String data = in.nextLine();

            // Split each line with new StringTokenizer
            StringTokenizer st = new StringTokenizer(data, ",");

            // Convert the first token with Double.parseDouble() and store it in col1[count]; store the second in col2[count].
            col1[count] = Double.parseDouble(st.nextToken());
            col2[count] = Double.parseDouble(st.nextToken());

            // Then add 1 to count
            count++;
        }

        // Close the scanner
        in.close();

        // Print how many rows were read
        System.out.println("Number of rows read: " + count);

        // Step2: Sum each column
        double sum1 = 0;
        double sum2 = 0;
        for (int i = 0; i < count; i++) {
            sum1 += col1[i];
            sum2 += col2[i];
        }
        // Print each sum with 2 decimal places
        System.out.printf("Sum of column 1: %.2f%n", sum1);
        System.out.printf("Sum of column 2: %.2f%n", sum2);

        // Step3: Ask the user for numbers to search
        Scanner kb = new Scanner(System.in);
        while (true) {
            System.out.print("Search for (press Enter to finish): ");
            String line = kb.nextLine();

            // stop if the line is empty
            if (line.isEmpty()) {
                break;
            }

            double target = Double.parseDouble(line);

            // Search column 1 first, then column 2
            int index1 = linearSearch(col1, count, target);
            if (index1 != -1) {
                System.out.println(line + " found in column 1, row " + (index1 + 1));
            } else {
                int index2 = linearSearch(col2, count, target);
                if (index2 != -1) {
                    System.out.println(line + " found in column 2, row " + (index2 + 1));
                } else {
                    System.out.println(line + " not found");
                }
            }
        }
        kb.close();
    }
}
