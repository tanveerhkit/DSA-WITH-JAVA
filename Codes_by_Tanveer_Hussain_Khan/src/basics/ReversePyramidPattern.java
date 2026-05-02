package basics;

public class ReversePyramidPattern {
    public static void main(String[] args) {
        int n = 5;

        // Start from n and count down to 1
        for (int i = n; i >= 1; i--) {
            
            // 1. Print leading spaces
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }

            // 2. Print stars (2*i - 1)
            for (int k = 1; k <= (2 * i - 1); k++) {
                System.out.print("*");
            }

            // 3. New Line
            System.out.println();
        }
    }
}
