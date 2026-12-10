import java.util.LinkedList;
import java.util.List;
import java.util.ArrayList;

public class Tokenizer {

    private static LinkedList<Token> tokens = new LinkedList<Token>();
    private static String expression;
    private static int currentIndex;
    private static int parenthesesOpened;
    private static boolean operatorPrev;

    /* 
    input - a String of an expression such as "9+3 /1"
    returns - a linked list of each token provided in the expression

    NULL CASES:
    double operators - " 9 +* 5"
    inconsistent parentheses - "8 + 5)"  
    double decimals - "9.2.3"
    ends in operator = " 9 + "

    special case: minus can come after operators -> it turns into negative
    */
    public static List<Token> tokenize (String exp) {
        char thisChar = ' ';
        currentIndex = 0;
        tokens.clear();
        expression = exp;
        parenthesesOpened = 0;

        // iterate through each character in the expression provided
        // separate each variable by their respective tokens
        for (; currentIndex < exp.length(); currentIndex++) {
            thisChar = exp.charAt(currentIndex);

            // ignore white space
            if (thisChar == ' ') {
                continue;
            } 
            
            // identify whether operator, parentheses, or number
            if (thisChar == '*') {
                if (operatorPrev) return null;
                operatorPrev = true;
                tokens.push(new Token("*","Multiply","Operator"));
            } else if (thisChar == '/') {
                if (operatorPrev) return null;
                operatorPrev = true;
                tokens.push(new Token("/","Divide","Operator"));
            } else if (thisChar == '+') {
                if (operatorPrev) return null;
                operatorPrev = true;
                tokens.push(new Token("+","Plus","Operator"));
            } else if (thisChar == '/' ) {
                if (operatorPrev) return null;
                operatorPrev = true;
                tokens.push(new Token("-","Minus","Operator"));
            } else if (thisChar == '-') {
                if (tokens.size() == 0) {
                    tokens.push(new Token("NEG","Negative","Operator"));
                } else if (operatorPrev) { // negative can come after any number and still be valid
                    // if the negative comes after a plus or minus, change the previous operator
                    if (tokens.peek().getName().equals("Minus")) {
                        tokens.remove();
                        tokens.push(new Token("+","Plus","Operator"));
                    } else if (tokens.peek().getName().equals("Plus")) {
                        tokens.remove();
                        tokens.push(new Token("-","Minus","Operator"));
                    } else if (tokens.peek().getName().equals("Negative")) {
                        tokens.remove();
                    } else {
                        tokens.push(new Token("NEG","Negative","Operator"));
                    }
                } else {
                    operatorPrev = true;
                    tokens.push(new Token("-","Minus","Operator"));
                }
            } else if (thisChar == '(') { // check for parentheses
                operatorPrev = true;
                tokens.push(new Token("(","OpenParentheses","Operator"));
                parenthesesOpened++;
            } else if (thisChar == ')') {
                if (operatorPrev && !(tokens.peek().getName().equals("OpenParentheses"))) return null;
                if (parenthesesOpened < 1) return null; // can't close without an open parentheses 
                parenthesesOpened--;
                
                tokens.push(new Token(")","CloseParentheses","Parentheses"));
                operatorPrev = false;
            } else if (thisChar >= '0' && thisChar <= '9') { // if currently an integer
                try {
                    tokens.push(new Token(getNumber(),"Number","Number"));
                } catch (NumberFormatException nfe) {
                    return null;
                }
                operatorPrev = false;
        
            } else { // if not operator and not integer return null

                return null;
            }
        }

        if (operatorPrev) return null;

        List<Token> ret = Parser.inToPost(tokens);
        return ret;
    }

    // identify the length of the number and returnt eh whole decimal if necessary
    public static String getNumber() throws NumberFormatException {
        int numDecimal = 0;
        String thisString = "";
        char c;

        // keeps recording the next character until no longer number
        while (currentIndex < expression.length()) {
            c = expression.charAt(currentIndex);

            if (c <= '9' && c >= '0') {
                thisString += String.valueOf(c);
            } else if (c == '.') {
                if (++numDecimal > 1) {
                    throw new NumberFormatException();
                }
                thisString += String.valueOf(c);
            } else {
                currentIndex--;
                return thisString;
            }

            currentIndex++;
        }

        return thisString;
    }

    public static void main(String[] args) {

        List<String> myList = new ArrayList<String>();
        myList.add("B");
        myList.add("C");
        System.out.println(myList.toString());

        List<Token> postfix = tokenize("3*(2+(8-5)*4)-6/2");
        System.out.println(postfix.toString());
        
    }
}