package day7;
public class Remove_vowels{
    public static void main(String[] args) {
        String input = "java is a good language";
        String output = "";

        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);

            
            if (ch != 'a' && ch != 'e' && ch != 'i' && ch != 'o' && ch != 'u' &&
                ch != 'A' && ch != 'E' && ch != 'I' && ch != 'O' && ch != 'U') {

                output = output + ch;  
            }
        }

        System.out.println("Original: " + input);
        System.out.println("Without vowels: " + output);
    }
}
