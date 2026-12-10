## Data Model

Component       Data Type       Purpose
Expression      String          Stores original input
Token type      String          Stores the type of the token
Token value     String          Stores the value of the token as a string
Token priority  int             Stores the priority the token has compared to othjer tokens
InfixExpression List<Tokens>    Store tokens in the original order of the string
PostExpression  List<Tokens>    Stores tokens in postfix notation or reverse-polish notation
Result          String          Stores the result output or error output 

## Architecture Diagram
1. User Input 
2. Tokenizer 
3. Parser       <--|Infix Tokens|
4. Evaluator    <--|Postfix Tokens|
5. Result

## Invariants

Token - every token has a valid token type and a corresponding value
Token List - list of tokens retains original ordering
Operator Stack - LIFO stack containing only operator and parehteses
Postfix Output - Contains no parentheses

## Justification of Central Data Structures

# Operator Stack
LIFO ordering allows instand access to recent oeprands
Ensures operator precedence for evaluation

# Queue via Linked List
FIFO ordering allows tokens to retain same ordering as user input
Allows instant access to tail for FIFO behavior 

# ArrayList via LinkedList
FIFO ordering allows tokens to retain ordering 
Ensures operator precedence based on added values