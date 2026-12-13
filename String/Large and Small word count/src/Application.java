import java.util.Scanner;

public class Application {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String s = sc.nextLine();

        s = s.trim();

        s = s.replaceAll("[^a-zA-Z\\s]", "");

        String[] words = s.split("\\s+");

        String maxW = "", minW = "";

        int max = 0, min = 999;

        for (String word : words) {

            int len = word.length();

            // Check largest word
            if (len > max) {
                max = len;
                maxW = word;
            }

            // Check smallest word
            if (len < min) {
                min = len;
                minW = word;
            }
        }

        System.out.println("----------------------------");

        System.out.println("Largest Word: " + maxW);
        System.out.println("Length: " + max);

        System.out.println("Smallest Word: " + minW);
        System.out.println("Length: " + min);

        System.out.println("----------------------------");

        sc.close();
    }
}