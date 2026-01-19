import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Score {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int count = 0;
        int input;
        System.out.print("Enter a test score. ");
        System.out.print("Enter a test score. ");
        input = scanner.nextInt();
        while (input != -1) {
            count++;
            System.out.print("Enter a test score. ");
            input = scanner.nextInt();
        }
    }
}