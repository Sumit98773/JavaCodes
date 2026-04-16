public class ArrayLoop {
    public ArrayLoop() {
    }

    public static void main(String[] args) {
        int[] a = new int[3];
        int x = 0;                 // declare x before using it
        for (int i = 0; i < a.length; i++) {
            a[i] = i + 1;
            x = x + 10;
        }
    }
}