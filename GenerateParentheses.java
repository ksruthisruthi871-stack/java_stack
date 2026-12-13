
public class GenerateParentheses {

    static void generate(
        String result, int open, int close, int n) {

        if (result.length() == 2 * n) {
            System.out.println(result);
            return;
        }

        // Add opening bracket
        if (open < n) {
            generate(result + "(", open + 1, close, n);
        }

        // Add closing bracket
        if (close < open) {
            generate(result + ")", open, close + 1, n);
        }
    }

    public static void main(String[] args) {

        int n = 3;

        generate("", 0, 0, n);
    }
}
