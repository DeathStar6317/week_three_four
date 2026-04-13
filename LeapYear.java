import java.util.Scanner;

public class LeapYear {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a year: ");
        int year = sc.nextInt();

        // Check for valid Gregorian year
        if (year < 1582) {
            System.out.println("Please enter a year >= 1582.");
        } else {

            // ----------- PART 1: Multiple if-else -----------
            if (year % 4 == 0) {
                if (year % 100 == 0) {
                    if (year % 400 == 0)
                        System.out.println("Using multiple if-else: Year is a Leap Year");
                    else
                        System.out.println("Using multiple if-else: Not a Leap Year");
                } else {
                    System.out.println("Using multiple if-else: Year is a Leap Year");
                }
            } else {
                System.out.println("Using multiple if-else: Not a Leap Year");
            }

            // ----------- PART 2: Single if with logical operators -----------
            if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0))
                System.out.println("Using single condition: Year is a Leap Year");
            else
                System.out.println("Using single condition: Not a Leap Year");
        }

        sc.close();
    }
}