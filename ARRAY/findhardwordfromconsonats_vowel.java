

import java.util.Scanner;

public class findhardwordfromconsonats_vowel {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            String s = scanner.nextLine().toLowerCase();

            int vowels = 0;
            int consonants = 0;
            int consecutiveConsonants = 0;
            boolean hard = false;

            for (int i = 0; i < s.length(); i++) {
                char ch = s.charAt(i);

                if (ch == 'a' || ch == 'e' || ch == 'i'
                        || ch == 'o' || ch == 'u') {
                    vowels++;
                    consecutiveConsonants = 0;
                } else if (Character.isLetter(ch)) {
                    consonants++;
                    consecutiveConsonants++;
                    if (consecutiveConsonants >= 3) {
                        hard = true;
                    }
                } else {
                    consecutiveConsonants = 0;
                }
            }

            if (consonants > vowels || hard) {
                System.out.println("Hard");
            } else {
                System.out.println("Easy");
            }
        }
    }
}
