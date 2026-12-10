

The tests verify that the expression calculator correctly handles arithmetic operations, operator precedence, parentheses, decimal values, negative values, and invalid input.

## Test Categories

| Category | Description |
|---|---|
| Basic arithmetic | Addition, subtraction, multiplication, and division |
| Operator precedence | Multiplication and division before addition and subtraction |
| Parentheses | Parentheses changing the order of evaluation |
| Decimal values | Expressions containing decimal numbers |
| Negative values | Negative numbers and negative results |
| Boundary cases | Zero and simple single-value expressions |
| Invalid input | Empty expressions, invalid operators, and malformed expressions |
| Division errors | Division by zero |

## Representative Test Cases

| Test Case | Input | Expected Behavior |
|---|---|---|
| Addition | `2 + 3` | Returns `"5"` |
| Subtraction | `10 - 4` | Returns `"6"` |
| Multiplication | `4 * 5` | Returns `"20"` |
| Division | `20 / 4` | Returns `"5"` |
| Precedence | `2 + 3 * 4` | Returns `"14"` |
| Parentheses | `(2 + 3) * 4` | Returns `"20"` |
| Decimal addition | `2.25 + 2.25` | Returns `"4.5"` |
| Negative result | `5 - 15` | Returns `"-10"` |
| Division by zero | `10 / 0` | Returns an error message |
| Empty expression | `` | Returns an error message |
| Invalid operator | `5 $ 3` | Returns an error message |
| Missing parenthesis | `(2 + 3` | Returns an error message |
| Consecutive operators | `5 + * 3` | Returns an error message |

## Automated Tests

The test suite contains:

- 20 valid expression tests
- 5 invalid expression tests
- 25 total automated tests

Tests were executed using:

```bash
mvn test