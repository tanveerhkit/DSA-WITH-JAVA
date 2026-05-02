package basics;

import java.util.scanner;

public class sumoftwo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the first number");
        int n = sc.nextInt();
        System.out.println("enter the second number");
        int m = sc.nextInt();
        int sum = n + m;
        System.out.println("the sum of two numbers is" + sum);
    }
}