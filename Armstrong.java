import java.util.Scanner;

public class Armstrong {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        int n = sc.nextInt();

        int original = n;
        int sum = 0;
        int digits = String.valueOf(n).length();

        while (n > 0) {
            int digit = n % 10;
            sum += (int) Math.pow(digit, digits);
            n = n / 10;
        }

        if (original >= 0 && original == sum)
            System.out.println("Armstrong Number");
        else
            System.out.println("Not Armstrong");
    }
}
