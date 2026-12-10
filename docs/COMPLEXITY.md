Complexity for operations: 

Tokenize: O(n) Space, O(n) time 
Each token/char is processed once, one pass through input

Shunting Yard (Core Algorithm): O(n) space and time 
Each token is pushed/popped at most once, at most n stack operations

Postfix evaluation: O(n) space and time 
each postifx token is processed once, one pass through the postfix list

Complete calculation: O(n) space and time 
Stages run sequentially, O(n) + O(n) + O(n) = O(3n)
