public class countdigitofanumber {
    public static void main(String[] args) {
        int number = 12345; // Example number
        int count = 0;
        int temp = number;

        while (temp != 0) {
            temp /= 10; // Remove the last digit
            count++; // Increment the count
        }

        System.out.println("Number of digits in " + number + " is: " + count);
    }

}
