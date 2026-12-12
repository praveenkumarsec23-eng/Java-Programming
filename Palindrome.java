import java.util.Scanner;
public class Palindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a non-negative number: ");
        int n = sc.nextInt();
        if (n < 0) {
            System.out.println("Negative numbers are not treated as palindromes here.");
        } else {
            int original = n, reverse = 0;
            while (n > 0) {
                reverse = reverse * 10 + n % 10;
                n /= 10;
            }
            System.out.println(original == reverse ? "Palindrome" : "Not Palindrome");
        }
        sc.close();
    }
}
