public class Token {
    // NOTE: we will be treating openParenthesis as a type-operator

    private String type; // can be operator, parentheses, or number (or negative)
    private String name; // can be plus, minus, multiply...
    private String val; // actual character in java
    private int priority; // used for order of operations

    public Token(String value, String name, String type) {
        this.type = type;
        this.val = value;
        this.name = name;
        if (name.equals("Multiply")) priority = 2;
        else if (name.equals("Divide")) priority = 2;
        else if (name.equals("Add")) priority = 1;
        else if (name.equals("Minus")) priority = 1;
        else if (name.equals("OpenParentheses")) priority = 3;
        else if (name.equals("CloseParentheses")) priority = 3;
        else if (name.equals("Negative")) priority = 5;
    }

    public int getPriority() {
        return priority;
    }

    public String getType() {
        return type;
    }

    public String getName() {
        return name;
    }

    public String getValue() {
        return val;
    }

    public String toString() {
        String ret = val;
        ret += " ";
        return ret;
    }

}