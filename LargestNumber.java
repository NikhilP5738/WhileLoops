import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class LargestNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int largestNumber = scanner.nextInt();
        int currentNumber;
        boolean firstInput = true;
        System.out.print("Enter a number. (enter 0 to stop)");
        while (true) {
            currentNumber = scanner.nextInt();
            if (currentNumber == 0) {
                break;
            }
            if (firstInput || currentNumber > largestNumber) {
                largestNumber = currentNumber;
                firstInput = false;
            }
        }
        scanner.close();
        if (firstInput) {
            System.out.println("No numbers found.");
        } else {
            System.out.println("The largest number is: " + largestNumber);
        }


    }
}