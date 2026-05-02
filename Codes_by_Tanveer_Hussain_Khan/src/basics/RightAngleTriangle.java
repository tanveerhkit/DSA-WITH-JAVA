package basics;

public class RightAngleTriangle {
    public static void main(String[] args) {
        int n = 5; // Change this to set the height of the triangle

        // Loop for rows
        for (int i = 1; i <= n; i++) {

            // Loop for stars in each row
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }

            // Move to next line
            System.out.println();
        }
    }
}
