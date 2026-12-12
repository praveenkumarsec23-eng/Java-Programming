public class ReverseString {
    public static void main(String[] args) {
        String str = "Praveen";
        String reverse = new StringBuilder(str).reverse().toString();
        System.out.println("Reverse: " + reverse);
    }
}
