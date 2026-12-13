import java.util.*;

public class Application {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a sentence:");
        String sentence = sc.nextLine();

        String words[] = sentence.split("\\s+");

        int max = -1;
        int min = Integer.MAX_VALUE;

        String maxWord = "";
        String minWord = "";

        for (int i = 0; i < words.length; i++) {

            int count = 0;

            for (int j = 0; j < words[i].length(); j++) {

                char ch = Character.toLowerCase(words[i].charAt(j));

                if (ch == 'a' || ch == 'e' || ch == 'i' ||
                        ch == 'o' || ch == 'u') {

                    count++;
                }
            }

            if (count > max) {
                max = count;
                maxWord = words[i];
            }

            if (count < min) {
                min = count;
                minWord = words[i];
            }
        }

        System.out.println("Highest Vowel Word: " + maxWord);
        System.out.println("Highest Vowel Count: " + max);

        System.out.println("Lowest Vowel Word: " + minWord);
        System.out.println("Lowest Vowel Count: " + min);

        sc.close();
    }
}