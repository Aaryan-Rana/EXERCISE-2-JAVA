//FOR STRING PRINT ITS LENGTH , UPPERCASE AND LOWERCASE VERSION, AND WHETHER IT CONTAINS WORD "JAVA"

public class Exercise11 {
    public static void main(String[] args) {
        String str = "Hello";
        System.out.println("Length of the string: " + str.length());
        System.out.println("Uppercase version: " + str.toUpperCase());
        System.out.println("Lowercase version: " + str.toLowerCase());
        System.out.println("Contains 'Java': " + str.contains("Java"));
    }
}
