public class Calculator {
    private final Evaluator evaluator;

    public Calculator() {
        this.evaluator = new Evaluator(); //create an instance of the Evaluator class to use for evaluating expressions
    }

    public String calculate(String expression){ //take in a string expression and return the result as a string
        try {
            double result = evaluator.evaluate(expression); //evaluate the expression using the Evaluator class
            if(result == (long) result) {
                return String.valueOf((long) result); //if the result is a whole number, return it as a long to avoid decimal point
            }
            return String.valueOf(result); //else return the result as a double
        } catch (IllegalArgumentException | ArithmeticException e) { //if there is an error in the expression, catch the exception and return the error message
            return "Error: " + e.getMessage();
        }catch(Exception e) { //catch any other unexpected exceptions and return it
            return "Error: invalid expression.";
        }
    }
}
