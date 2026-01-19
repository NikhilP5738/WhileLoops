//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class MultiplicationTable {
    public static void main(String[] args) {
        int n = 5;
        int i = 1;
        System.out.println("Multiplication Table" + n);
        while (i <= 10) {
            System.out.println(n + "*" + i + "=" + (n * i));
            i++;
        }


    }
}