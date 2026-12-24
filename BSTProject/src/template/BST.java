package template;

public class BST<T extends Comparable<T>> implements iBST<T> {

	private BSTNode<T> root;

	public BST() {
		root = null;
	}

	public void inOrder() {
		System.out.print("[ ");
		inOrder(root);
		System.out.println("]");
		System.out.println();
	}

	private void inOrder(BSTNode<T> cur) {
		if (cur != null) {
			// TODO:
			// Recursively traverse the current node's left subtree.
			// print the current node data
			// Recursively traverse the current node's right subtree.
			inOrder(cur.left);
	        System.out.print(cur.data + " ");
	        inOrder(cur.right);
		}
	}

	public boolean insert(T data) {
		// nothing in the tree add new node and connect it to the root

		// TODO

		// tree not empty, search for a parent to connect to

		// TODO

		// there is a root node, so parent cannot be null
		// when parent is null return false meaning failure to insert

		// TODO

		// determine if the new value is going as left or right child

		// TODO
		if (root == null) {
	        // If the tree is empty, create a new node and make it the root
	        root = new BSTNode<>(data);
	        return true; // Insertion successful
	    }

	    BSTNode<T> parent = null;
	    BSTNode<T> current = root;

	    while (current != null) {
	        parent = current;

	        // If data is less than current node's data, go left
	        if (data.compareTo(current.data) < 0) {
	            current = current.left;
	        }
	        // If data is greater than current node's data, go right
	        else if (data.compareTo(current.data) > 0) {
	            current = current.right;
	        }
	        // If data already exists in the tree, return false
	        else {
	            return false;
	        }
	    }

	    // Create the new node with the given data
	    BSTNode<T> newNode = new BSTNode<>(data);

	    // Attach the new node to its parent
	    if (data.compareTo(parent.data) < 0) {
	        parent.left = newNode; // Insert as left child
	    } else {
	        parent.right = newNode; // Insert as right child
	    }

	    return true; // Insertion successful
	}
	

	// Search success when cur.data is not <, not >,
	// As it then must be EQUAL
	// in this case return parent to the matched cur

	// gurgle thru the tree & find the parent node of this T.
	// return it

	public BSTNode<T> search(T data) {
		BSTNode<T> cur = root;
		BSTNode<T> parent = null;

		while (cur != null) {
			if (data.compareTo(cur.data) < 0) {
				parent = cur;
				cur = cur.left;
			} else if (data.compareTo(cur.data) > 0) {
				parent = cur;
				cur = cur.right;
			} else
				return parent;
		}

		return parent;
	}

	// Helper function to find minimum value node in the subtree rooted at `cur`
	// The node with the smallest value greater than the value of the given node.

	public BSTNode<T> inOrderSuccessor(BSTNode<T> cur) {
		while (cur.left != null) {
			cur = cur.left;
		}
		return cur;
	}
	
	//handle three cases: leaf node / single child / two children
	public boolean remove(T key) {

		// TODO - update
		 if (root == null) {
		        // Tree is empty
		        return false;
		    }

		    if (root.data.equals(key) && root.left == null && root.right == null) {
		        // Special case: Removing the root when it's the only node in the tree
		        root = null;
		        return true;
		    }

		    return remove(key, root, null);
		}

		private boolean remove(T key, BSTNode<T> node, BSTNode<T> parent) {
		    if (node == null) {
		        // Node with the given key not found
		        return false;
		    }

		    int cmp = key.compareTo(node.data);

		    if (cmp < 0) {
		        // Key is smaller, go left
		        return remove(key, node.left, node);
		    } else if (cmp > 0) {
		        // Key is larger, go right
		        return remove(key, node.right, node);
		    } else {
		        // Key found, handle removal

		        // Case 1: Leaf node
		        if (node.left == null && node.right == null) {
		            if (parent.left == node) {
		                parent.left = null;
		            } else {
		                parent.right = null;
		            }
		        }
		        // Case 2: Node with only one child
		        else if (node.left == null || node.right == null) {
		            BSTNode<T> child = (node.left != null) ? node.left : node.right;
		            if (parent.left == node) {
		                parent.left = child;
		            } else {
		                parent.right = child;
		            }
		        }
		        // Case 3: Node with two children
		        else {
		            BSTNode<T> successor = findSuccessor(node.right);
		            node.data = successor.data;
		            // Remove the successor from the right subtree
		            remove(successor.data, node.right, node);
		        }
		        return true; // Removal successful
		    }
		}

		// Helper method to find the in-order successor
		private BSTNode<T> findSuccessor(BSTNode<T> node) {
		    while (node.left != null) {
		        node = node.left;
		    }
		    return node;
		}

}
