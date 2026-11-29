//COUNT VOWELS AND CONSONANTS IN A STRING. IGNORE SPACES AND NON LETTER CHARACTERS.

public class Exercise12 {
    public static void main(String[] args) {
        String name = "Alok";
        int vowelsCount = 0;
        int consonantsCount = 0;

        for (int i = 0; i < name.length(); i++) {
            char ch = Character.toLowerCase(name.charAt(i));
            if (Character.isLetter(ch)) {
                if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                    vowelsCount++;
                } else {
                    consonantsCount++;
                }
            }
        }

        System.out.println("Number of vowels: " + vowelsCount);
        System.out.println("Number of consonants: " + consonantsCount);
    }
}
