### ExpressionCalculator

## Problem Statement
CS2400 Final - create a calculator that takes in user input of numbers, parentheses, and mathematical operators 

## Features
- takes in an infix notation expression, calculates and prints a result
- allows operators like parentheses, multiplication, division, addition, and subtraction
- accepts whitespaces in the input string - skips past whitespaces in the actual code
- outputs error when invalid expression or divide by zero
- possible error inputs
    - 4 */ 3 
    - ) * 5 + 4
    - 4 / 0

## Requirements
- Java Development Kit (JDK)
- JUnit 5 (automated testing)
- A command-line terminal

## Set-Up
1. Install Java Development Kit (JDK)
2. Verify Installations
    java - version
3. Clone Repository
    git clone <https://github.com/skzworlddomination/ExpressionCalculator.git>
4. Navigate to project directory
5. Run the automated tests to verify setup

## Run Commands
- run the program and input expressions in the console to receive outputs

## Test Commands
- test commands in the test.java file through JUnit testing
- either hit play for each test opr do it all at once on the left side under the testing sidebar

## Sample Output

Input - "4+3 \*5"
Output -    postfix: [3,5,*,4,+] 
            result: 19

## Limitations
- does not accept operation outside the scope of this project
    - trig functions: sin, cos, tan
    - special constants: pi, e
    - variables: x, y, z
    - exponents: ^ or sqrt

## Team Memebers
- Lyron Nguyen
- Leo Zhang

## AI Disclosure
AI was used for program testing and work distribution