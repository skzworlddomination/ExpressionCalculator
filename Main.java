import java.util.Scanner;
public class Main {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        Calculator calc = new Calculator(); 

        System.out.println("Expression Calculator");
        System.out.println("Type 'exit' to quit the program.");

        while (true) {
            System.out.print("Enter an expression: ");
            String expression = input.nextLine();

            if (expression.equalsIgnoreCase("exit")) {
                System.out.println("Exiting the calculator. Goodbye!");
                break;
            }

            String result = calc.calculate(expression);
            System.out.println("Result: " + result);
        }
        input.close();
        System.out.println("see you later!");
    }
}
