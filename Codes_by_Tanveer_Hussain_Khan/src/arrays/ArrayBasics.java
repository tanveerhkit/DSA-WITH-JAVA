package arrays;

import java.util.Arrays;

public class ArrayBasics {
    public static void main(String[] args) {
        System.out.println("--- Array Basics Demo ---");

        // 1. Declaration and Initialization
        int[] numbers = {10, 20, 30, 40, 50};
        
        // 2. Accessing elements
        System.out.println("First element: " + numbers[0]);
        System.out.println("Array Length: " + numbers.length);

        // 3. Modifying elements
        numbers[2] = 35;
        System.out.println("Modified Array: " + Arrays.toString(numbers));

        // 4. Simple Loop
        System.out.print("Looping through array: ");
        for (int num : numbers) {
            System.out.print(num + " ");
        }
        System.out.println("\n-------------------------");
    }
}
