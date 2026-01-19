import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class TypingNumbers {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int count = 0;
        int input;
        System.out.print("Enter a numbers. Type 0 to stop ");
        System.out.print("Enter a number ");
        input = scanner.nextInt();
        while (input != 0) {
            count++;
            System.out.print("Enter a number ");
            input = scanner.nextInt();
        }
        System.out.println("You have " + count + " typed numbers before 0");
        scanner.close();
    }
}