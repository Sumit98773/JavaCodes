public class starpyramid {
    public static void main(String[] args) {
        int rows = 5; // You can change this value to print more or fewer rows

        for (int i = 1; i <= rows; i++) {
            // Print spaces
            for (int j = 1; j <= rows - i; j++) {
                System.out.print(" ");
            }
            // Print stars
            for (int k = 1; k <= (2 * i - 1); k++) {
                System.out.print("*");
            }
            // Move to the next line after printing each row
            System.out.println();
        }
    }

}
