public class StringPalindrome {
    public static void main(String[] args) {
        String str = "madam";
        String reverse = new StringBuilder(str).reverse().toString();
        System.out.println(str.equalsIgnoreCase(reverse) ? "Palindrome" : "Not Palindrome");
    }
}
