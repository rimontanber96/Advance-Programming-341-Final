

import java.util.Scanner;

public class Application {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String s = sc.nextLine();
        s= s.trim();

        s = s.replaceAll(".", ""); // Remove punctuation

        String[] words = s.split(" "); // Split sentence into words

        String maxV = "", minV = "", maxC = "", minC = ""; // Longest and shortest vowel words

        int maxVL = 0, minVL = 999, maxCL = 0, minCL = 999; // Vowel word lengths


        for (String word : words) {

            char ch = word.toLowerCase().charAt(0); // Get first character

            int len = word.length(); // Calculate word length

            // Check vowel
            if ("aeiou".indexOf(ch) != -1) {

                if (len > maxVL) {
                    maxVL = len;
                    maxV = word;
                }

                if (len < minVL) {
                    minVL = len;
                    minV = word;
                }
            }

            // Check consonant
            else {

                if (len > maxCL) {
                    maxCL = len;
                    maxC = word;
                }

                if (len < minCL) {
                    minCL = len;
                    minC = word;
                }
            }
        }

        System.out.println("--------------------------------");

        System.out.println("Longest Vowel Word: " + maxV);
        System.out.println("Length: " + maxVL);

        System.out.println("Shortest Vowel Word: " + minV);
        System.out.println("Length: " + minVL);

        System.out.println("--------------------------------");

        System.out.println("Longest Consonant Word: " + maxC);
        System.out.println("Length: " + maxCL);

        System.out.println("Shortest Consonant Word: " + minC);
        System.out.println("Length: " + minCL);

        System.out.println("--------------------------------");

    }
}