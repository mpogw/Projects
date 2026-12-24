package template;

public class YourLinkedListStack implements YourStack {
	// YOU MUST USE THIS IMPLEMENTATION - just code the methods
	private YourStackNode head = null;
	private Integer size = 0;
	
	
	@Override
	public void push(Double i) {
		YourStackNode newNode = new YourStackNode();
	    newNode.setItem(i); 
	    newNode.setNext(head);
	    head = newNode;
	    size++;
	}	
	
	

	@Override
	public Double pop() {
		if (isEmpty()) {
			return null;
		}
		double data = head.getItem();
		head=head.getNext();
		size--;
		return data;
	}

	@Override
	public Integer size() {
		return size;
	}
	@Override
	public boolean isEmpty() {
		return head==null;
	}
	@Override
	public boolean isFull() {
		return false;
	}
}
