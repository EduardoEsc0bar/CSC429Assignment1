import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author eduardoescobar
 */
public class BTree {
    private int m;
    private Node root;

    public BTree(int m) {
        this.m = m;
        this.root = new Node(m);
    }

    public Node getRoot() {
        return root;
    }

    public int getM() {
        return m;
    }

    public void setRoot(Node root) {
        this.root = root;
    }

    public Node findInsertLeafNode(int targetKey) {
        if (root == null) {
            return null;
        }
        return findInsertLeafNode(root, targetKey);
    }

    public Node findInsertLeafNode(Node tree, int targetKey) {
        //If the current node is a leaf, then just return it
        if (tree.isLeaf()) {
            return tree;
        }

        Node targetChildNode;
        //Get the child reference to the key value
        targetChildNode = tree.getChild(targetKey);

        // Recursively search the proper subtree
        return findInsertLeafNode(targetChildNode, targetKey);
    }

    public Node splitLeaf(Node node, int middleIndex) {
        Node splitRight;
        splitRight = node.copy(middleIndex + 1, node.keys.size() - 1);
        splitRight.parent = node.parent;

        node.removeRange(middleIndex, node.keys.size() - 1);

        return splitRight;
    }

    public Node splitInternal(Node node, int middleIndex) {
        Node splitRight;
        Node splitLeftLastChild;

        splitLeftLastChild = node.child.get(middleIndex);

        //Create a new node for the right side of the split
        splitRight = node.copy(middleIndex + 1, node.keys.size() - 1);
        splitRight.parent = node.parent;

        splitRight.setParentOnAllChildren(splitRight);

        //Remove the keys that went into the split right node from the original node
        //      (node is now the left side of the split)
        node.removeRange(middleIndex, node.keys.size() - 1);

        //Remove last child from left side (because it is pointing to last child of right side)
        node.child.remove(node.child.size() - 1);

        //Insert the left side last child (otherwise last child
        //          would be missing for left side of split)
        node.child.add(splitLeftLastChild);

        return splitRight;
    }


public Node createNewNode(int key, Employee value, Node leftChild, Node rightChild) {
    Node node = new Node(m);

    //Add all data to the new node
    node.keys.add(key);
    node.values.add(value);
    node.child.add(leftChild);
    node.child.add(rightChild);

    // The new node should be the parent of both the left and right children
    leftChild.parent = node;
    rightChild.parent = node;

    return node;
}


    public void insertParent(int key, Employee value, Node child) {
        Node parent = child.parent;
        parent.insert(key, value, child);

        //Check if parent needs to be split. There should
        //  be m children or m-1 keys at most. For a leaf
        //      node it should check how many keys there are.
        if (parent.keys.size() >= parent.m) {
            int middleIndex;
            int keyMovingToParent;
            Employee valueMovingToParent;
            Node splitRight;

            middleIndex = parent.keys.size() / 2;

            //Get key and value to move up to parent
            keyMovingToParent = parent.keys.get(middleIndex);
            valueMovingToParent = parent.values.get(middleIndex);

            splitRight = splitInternal(parent, middleIndex);

            //If the parent does not have a parent, then create a new
            //node (this will become the root [of course since roots don't have parents])
            if (parent.parent == null) {
                root = createNewNode(keyMovingToParent, valueMovingToParent, parent, splitRight);
            } else {
                //Insert the middle key/value from the split into the paren
                insertParent(keyMovingToParent, valueMovingToParent, splitRight);
            }
        }// end - big if statement
    }

    public void insert(int key, Employee value) {
        //Find the leaf node where the /key/value pair should be inserted
        Node node = findInsertLeafNode(key);

        if(node == null) {
            //If node is null, then the tree is empty. Need to create a new node instance.
            Node root = new Node(m);
            node = root;
        }

        // Insert the key/value pair in the node
        node.insert(key,value, null);

        if(node.keys.size() >= node.m) {
            int middleIndex = node.keys.size() / 2;
            int newParentKey = node.keys.get(middleIndex);

            //Save middle index key and value in
            //      local variables (will be moved up a level into parent)
            Employee newParentValue = node.values.get(middleIndex);

            Node splitRight = splitLeaf(node, middleIndex);

            if(node.parent == null) {
                root = createNewNode(newParentKey, newParentValue, node, splitRight);
            } else {
                insertParent(newParentKey, newParentValue, splitRight);
            }
        }
    }

    //find method - It should take an employee id as a parameter and return the employee
    public Employee find(int targetKey) {
        if (root == null) {
            return null;
        }
        return find(root, targetKey);
    }

    // helper method to help with recursion
    private Employee find(Node node, int targetKey) {
        int i = 0;

        // Find first key >= targetKey
        while (i < node.keys.size() && targetKey > node.keys.get(i)) {
            i++;
        }

        // If we found exact match, return corresponding Employee
        if (i < node.keys.size() && targetKey == node.keys.get(i)) {
            return node.values.get(i);
        }

        // If leaf and not found → not in tree
        if (node.isLeaf()) {
            return null;
        }

        // Otherwise search correct child
        return find(node.child.get(i), targetKey);
    }


    //  inorder traversal method -  It should recursively traverse the tree and print all employee data in order by id
    public void inorder() {
        if (root == null) {
            return;
        }
        inorder(root);
    }

    // helper method to help with recursion
    private void inorder(Node node) {
        if (node == null) {
            return;
        }

        int i;

        for (i = 0; i < node.keys.size(); i++) {

            // Visit left child first (if exists)
            if (!node.isLeaf()) {
                inorder(node.child.get(i));
            }

            // Print the employee data
            Employee emp = node.values.get(i);
            System.out.println("ID: " + emp.getId() + ", Name: " + emp.getName() + ", Salary: " + emp.getSalary());
        }

        // Visit last child
        if (!node.isLeaf()) {
            inorder(node.child.get(i));
        }
    }

}
