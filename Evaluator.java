import java.util.List;
import java.util.Stack;
public class Evaluator {
    public double evaluate (String expression){
        //calls tokenizer to tokenize the string expression into a list of tokens (postfix)
        List<Token> postfix = Tokenizer.tokenize(expression);

        //checks if the postfix is null or empty, if so throws an exception
        if (postfix == null || postfix.size() == 0) {
            throw new IllegalArgumentException("Invalid expression");
        }
        
        //intialize a stack to hold the values of the expression
        Stack<Double> values = new Stack<>();

        for (Token token : postfix) {
            if (token.getType().equals("Number")) { //if the type of the token is a number, push it onto the stack
                values.push(Double.parseDouble(token.getValue()));
            } 
            else if(token.getName().equals("Negative")) {
                if(values.isEmpty()) { //checks if the stack is empty, if so throws an exception because there is no number to negate
                    throw new IllegalArgumentException("Negative sign without a number, cannot compute"); 
                }
                double value = values.pop(); //pops the top value off the stack, negates it, and pushes it back onto the stack
                values.push(-value);

            }
            else if (token.getType().equals("Operator")) {
                if (values.size() < 2) { // <2 means there are one or less values on stack, which is not enough to perform operation
                    throw new IllegalArgumentException("Not enough values to perform operation");
                }
                double right = values.pop(); //first pop = second operand
                double left = values.pop(); //second pop = first operand
                double result = 0; //result of operation

                //operations (all operands are in left right format for division and subtraction)
                //ex: [2,3, -], first pop pops 3, second pops 2. if right = 3, left = 2, 2-3 = -1 
                if(token.getName() =="Plus"){
                    result = left + right;
                }
                else if(token.getName() =="Minus"){
                    result = left - right;
                }
                else if(token.getName() =="Multiply"){
                    result = left * right;
                }
                else if(token.getName() =="Divide"){
                    if(right == 0) { //if the second operand is zero (a/b or 3/0) return exception
                        throw new ArithmeticException("Dividing by zero results in undefined, therefore a mathmatical error");
                    }
                    result = left / right;
                }
                else{ //if the operator is not recognized, throw an exception
                    throw new IllegalArgumentException("Unknown operator: " + token.getName());
                }
                
                values.push(result); //push the result of the operation back onto the stack
            }
        }
        if (values.size() != 1) { //last check to make sure there is only one value left on the stack, if not, throw an exception
            throw new IllegalArgumentException("Invalid expression");
        }
        return values.pop(); //return the top value on the stack, which is the final result of the expression
    }
}
