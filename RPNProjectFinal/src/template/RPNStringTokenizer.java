package template;

import java.util.ArrayList;
import java.util.Scanner;

public interface RPNStringTokenizer {
	public static ArrayList<String> tokenize (String expression) {
		// take a string.  If it is valid RPN stuff - integers or operators
		// - then put them in a list for processing.
		// anything bad (not int or one of the operators we like) and return a null.

		// YOU WRITE THIS!
		ArrayList<String> tokens = new ArrayList<>();
        try (Scanner scanner = new Scanner(expression)) {
            while (scanner.hasNext()) {
                String token = scanner.next().trim();
                if (isInteger(token) || isOperator(token)) {
                    tokens.add(token);
                } else {
                    return null;
                }
            }
        }
        return tokens;
    }
	
    public static boolean isInteger(String str) {
        try {
            Integer.parseInt(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public static boolean isOperator(String str) {
        return str.equals("+") || str.equals("-") || str.equals("*") || str.equals("/");
    }
}