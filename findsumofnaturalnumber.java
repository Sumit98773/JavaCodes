public class findsumofnaturalnumber {

    public static void main(String[] args) {
        int n = 100000; // You can change this value to find the sum of natural numbers up to n
        int sum = 0;

        for (int i = 1; i <= n; i++) {
            sum += i; // Add the current number to the sum
        }

        System.out.println("The sum of the first " + n + " natural numbers is: " + sum);
    }
}
