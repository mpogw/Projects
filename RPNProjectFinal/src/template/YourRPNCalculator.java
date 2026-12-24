package template;

import java.util.ArrayList;

public class YourRPNCalculator implements SimpleRPNCalculator {
	// don't change these...
	YourStack theStack = null;
	
	public YourRPNCalculator(YourStack stack) {
		theStack = stack;
	}

	
	@Override
	public String calculate(String inputString) {
		// this is probably helpful, but you can remove...
		ArrayList<String> tokens = RPNStringTokenizer.tokenize(inputString);
		
		// here's the calculator logic!
		if (tokens == null) {
			String res="Invalid expression";
            return res;}
            
		try {
            for (String token : tokens) {
                if (RPNStringTokenizer.isInteger(token)) {
                    theStack.push(Double.parseDouble(token));
                } else if (RPNStringTokenizer.isOperator(token)) {
                    if (theStack.size() < 2) {
                    	String res="Insufficient operands";
                        return res;
                    }
                    double oper2 = theStack.pop();
                    double oper1 = theStack.pop();
                    double result = perform(oper1, oper2, token);
                    theStack.push(result);
                } else {
                	String res="Not a valid input";
                    return res;
                }
            }

            double finalR = theStack.pop();
            if (!theStack.isEmpty()) {
            	String res= "Too many operators or nums";
                return res;
            }

            return String.valueOf(finalR);
        } catch (IllegalStateException e) {
            String res="Error with expression";
            return res;
        }
		
    }

    private Double perform(Double oper1, Double oper2, String op) {
        switch (op) {
            case "+":
                return oper1 + oper2;
            case "-":
                return oper1 - oper2;
            case "*":
                return oper1 * oper2;
            case "/":
                if (oper2 == 0) {
                    System.out.println("Dividing by zero");
                }
                return oper1 / oper2;
            default:
				System.out.println("Trouble finding result");
				return 0.0;
        }
   
		
	}

}
