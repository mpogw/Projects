 package template;

import java.util.ArrayList;

public class YourArrayListStack implements YourStack {
	// YOU MUST USE THIS IMPLEMENTATION - just code the methods
	ArrayList<Double> theStack = new ArrayList<>();

	@Override
	public void push(Double i) {
		theStack.add(i);
	}

	@Override
	public Double pop() {
		if (isEmpty()) {
            return null;
        }
        return theStack.remove(theStack.size() - 1);
	}

	@Override
	public Integer size() {
		 return theStack.size();
	}
	@Override
	public boolean isEmpty() {
	     return theStack.isEmpty();
	    }
	@Override
	public boolean isFull() {
        return false;
    }

}
