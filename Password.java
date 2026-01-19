import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Password {
    public static void main(String[] args) {
       Scanner scanner = new Scanner(System.in);
       String CorrectPassword = "admin";
       String userInput = scanner.nextLine();
       do {
           System.out.println("Enter Your Password:");
           userInput = scanner.nextLine();
           if (!userInput.equals(CorrectPassword)) {
               System.out.println("Wrong Password");
           }
       } while (!userInput.equals(CorrectPassword));
       System.out.println("Correct Password! Access granted!");
       scanner.close();
    }
}