
import java.util.*;

public class PostfixEvaluation {
    public static void main(String[] args) {

        String expression = "52+3*";

        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < expression.length(); i++) {

            char ch = expression.charAt(i);

            if (Character.isDigit(ch)) {

                stack.push(ch - '0');
            }
            else {

                int b = stack.pop();
                int a = stack.pop();

                int result = 0;

                switch (ch) {

                    case '+':
                        result = a + b;
                        break;

                    case '-':
                        result = a - b;
                        break;

                    case '*':
                        result = a * b;
                        break;

                    case '/':
                        result = a / b;
                        break;
                }

                stack.push(result);
            }
        }

        System.out.println("Result: " + stack.pop());
    }
}
