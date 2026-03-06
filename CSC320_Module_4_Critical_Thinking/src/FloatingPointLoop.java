import java.util.Scanner;

public class FloatingPointLoop {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int count = 0;
        double total = 0.0;
        double number;
        double maximum = 0.0;
        double minimum = 0.0;
        double average;
        double interest;

        while (count < 5) {

            System.out.print("Enter floating-point value #" + (count + 1) + ": ");
            number = input.nextDouble();

            total = total + number;

            if (count == 0) {
                maximum = number;
                minimum = number;
            }

            if (number > maximum) {
                maximum = number;
            }

            if (number < minimum) {
                minimum = number;
            }

            count++;
        }

        average = total / 5.0;
        interest = total * 0.20;

        System.out.println("Total value entered: " + total);
        System.out.println("Average value: " + average);
        System.out.println("Maximum value: " + maximum);
        System.out.println("Minimum value: " + minimum);
        System.out.println("Interest on total at 20%: " + interest);

        input.close();
    }
}