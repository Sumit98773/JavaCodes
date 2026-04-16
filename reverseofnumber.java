public class reverseofnumber {
    public static void main(String[] args) {
        int num = 12345; // Number to be reversed
        int reversed = 0;

        while (num != 0) {
            int digit = num % 10; // Get the last digit
            reversed = reversed * 10 + digit; // Append the digit to the reversed number
            num /= 10; // Remove the last digit
        }

        System.out.println("Reversed number: " + reversed);
    }

}
