import java.util.LinkedList;
import java.util.List;
import java.util.ArrayList;

public class Parser {
    private static LinkedList<Token> operators;
    private static List<Token> values;
    private static Token current; // iterates through the input list
    private static Token temp; // used to iterate through operators 

    // takes a linked list of tokens ordered in reverse infix
    // returns a postfix formatted expression
    public static List<Token> inToPost (LinkedList<Token> reverseInfix) {
        values = new ArrayList<Token>();
        operators = new LinkedList<Token>();

        while (reverseInfix.size() > 0) {
            current = reverseInfix.removeLast();

            if (current.getType().equals("Number")) {
                values.add(current);
            } else if (current.getType().equals("Operator")) {
                // check priority for ordering
                if (operators.size() > 0) {
                    // if the operator in stack is of higher priority and it is not a parentheses
                    if (operators.peek().getPriority() > current.getPriority() && operators.peek().getPriority() != 3 && current.getPriority() != 3) {
                        values.add(operators.remove());
                    }
                }
                operators.push(current);
            } else if (current.getType().equals("Parentheses")) {
                // handles when we are dealing with parentheses
                temp = operators.remove();
                while (!(temp.getName().equals("OpenParentheses"))) {
                    values.add(temp);
                    temp = operators.remove();
                }   
            }
        }
        while (operators.size() > 0) {
            values.add(operators.remove());
        }

        return values;
    }
}
