public class Palindrome_String {
    public boolean ispalindrome(String s) {
        String original = s;
        String reversed = "";

        for (int i = s.length() - 1; i >= 0; i--) {
            reversed += s.charAt(i);
        }
        return original.equalsIgnoreCase(reversed);
    }

    public static void main(String[] args) {
        Palindrome_String palindrome = new Palindrome_String();
        System.out.println(palindrome.ispalindrome("madam"));
        System.out.println(palindrome.ispalindrome("Deba"));
        System.out.println(palindrome.ispalindrome("RaceCar"));
    }
}
