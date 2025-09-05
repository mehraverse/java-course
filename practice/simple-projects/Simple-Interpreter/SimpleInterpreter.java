
//parse expression
import java.util.Scanner;

public class SimpleInterpreter {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter an expression: ");
            String input = scanner.nextLine();
            try {
                double result = evaluateExpression(input);
                System.out.println("Result: " + result);
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    public static double evaluateExpression(String expression) throws Exception {
        // Remove whitespace
        expression = expression.replaceAll("\\s+", "");

        // Check for valid characters
        if (!expression.matches("[0-9+\\-*/().]+")) {
            throw new Exception("Invalid characters in expression");
        }
        // Evaluate the expression using a simple parser
        return new ExpressionParser(expression).parse();
    }

    private static class ExpressionParser {
        private final String expression;
        private int pos = -1;
        private int ch;// ASCII value for char a->97, b->98, etc.

        public ExpressionParser(String expression) {
            this.expression = expression;
            nextChar();
        }

        private void nextChar() {
            pos++;
            ch = pos < expression.length() ? expression.charAt(pos) : -1;
        }

        public double parse() throws Exception {
            double result = parseExpression();
            // If there are any characters left in the expression, it is invalid
            // because we expect to consume the entire expression

            if (pos < expression.length()) {
                throw new Exception("Unexpected character: " + (char) ch);
            }
            return result;
        }

        private double parseExpression() throws Exception {
            // Parse a term, which can be a number or a parenthesized expression
            // then handle addition and subtraction
            double result = parseTerm();
            while (true) {
                if (ch == '+') {
                    nextChar();
                    result += parseTerm();
                } else if (ch == '-') {
                    nextChar();
                    result -= parseTerm();
                } else {
                    return result;
                }
            }
        }

        private double parseTerm() throws Exception {
            // Parse a factor, which can be a number or a parenthesized expression
            // then handle multiplication and division
            double result = parseFactor();
            while (true) {
                if (ch == '*') {
                    nextChar();
                    result *= parseFactor();
                } else if (ch == '/') {
                    nextChar();
                    double divisor = parseFactor();
                    if (divisor == 0) {
                        throw new Exception("Division by zero");
                    }
                    result /= divisor;
                } else {
                    return result;
                }
            }
        }

        private double parseFactor() throws Exception {
            // Parse a number or a parenthesized expression
            if (ch == '(') {
                nextChar(); // Skip '('
                // Parse the expression inside the parentheses
                double result = parseExpression();
                if (ch != ')') {
                    throw new Exception("Missing closing parenthesis");
                }
                nextChar(); // Skip ')'
                return result;
                // If the character is a digit, parse a number
            } else if (Character.isDigit(ch)) {
                StringBuilder sb = new StringBuilder();
                while (Character.isDigit(ch) || ch == '.') {
                    sb.append((char) ch);
                    nextChar();
                }
                return Double.parseDouble(sb.toString());
            } else {
                throw new Exception("Unexpected character: " + (char) ch);
            }
        }

    }
}
