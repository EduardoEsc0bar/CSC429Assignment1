import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author eduardoescobar
 */
class Node {
    List<Integer> keys;
    List<Node> child;
    List<Integer> values;
    int m;
    Node parent;

    public Node(int m) {
        this.m = m;
        keys = new ArrayList<>();
        child = new ArrayList<>();
        values = new ArrayList<>();
    }



    public Node getParent() {
        return parent;
    }

    public void setParent(Node parent) {
        this.parent = parent;
    }

    public int getM() {
        return m;
    }

    public void setM(int m) {
        this.m = m;
    }

    public List<Integer> getValues() {
        return values;
    }

    public void setValues(List<Integer> values) {
        this.values = values;
    }

    public List<Node> getChild() {
        return child;
    }

    public void setChild(List<Node> child) {
        this.child = child;
    }

    public List<Integer> getKeys() {
        return keys;
    }

    public void setKeys(List<Integer> keys) {
        this.keys = keys;
    }

    public Node getChild(int targetKey) {
        for (int i = 0; i < keys.size() - 1; i++) {
            if (keys.get(i).equals(targetKey)) {
                return child.get(i);
            }
        }
        return child.get(keys.size() - 1);
    }

    public void setParentOnAllChildren(Node newParent) {
        for (int i = 0; i < child.size() - 1; i++) {
            child.get(i).setParent(newParent);
        }
    }

    public boolean isLeaf() {
        return child.size() == 0;
    }

    public boolean hasKey(int targetKey) {
        for (int i = 0; i < keys.size() - 1; i++) {
            if (keys.get(i).equals(targetKey)) {
                return true;
            }
        }
        return false;
    }

    public Node copy(int startIndex, int endIndex) {
        Node node = new Node(this.m);
        node.setParent(this.parent);

        //Only adding keys/values/children for items in the given index range
        for(int i = startIndex; i < endIndex; i++) {
            //Add the current key to the new node's list of keys
            node.keys.add(this.keys.get(i));

            //Add the current value to the new node's list of values
            node.values.add(this.values.get(i));

            // Add the current child to the new node's list of children (if there are children)
            if(this.child.size() > 0) {
                node.child.add(this.child.get(i));
            }
        }

        // Copy child subtree for target keys greater than all keys (this is outside the for loop)
        if (this.child.size() > 0) {
            node.child.add(this.child.get(endIndex + 1));
        }

        return node;
    }

    public void insert(int key, int value, Node childForKey) {
        childForKey.keys.add(key);
        childForKey.values.add(value);

        if (childForKey != null) {
            this.child.add(childForKey);
        }

        int i;
        i = keys.size() - 1;

        while((i>0) && (keys.get(i-1) > keys.get(i))) {
            int temp;
            temp = keys.get(i);
            keys.set(i, keys.get(i-1));
            keys.set(i-1, temp);

            temp = values.get(i);
            values.set(i, values.get(i-1));
            values.set(i-1, temp);
            if (childForKey != null) {
                temp = childForKey.keys.get(i);
                childForKey.keys.set(i, childForKey.keys.get(i+1));
                childForKey.keys.set(i+1, temp);
            }
            i--;
        }
    }

    public void removeRange(int startIndex, int endIndex) {
        List<Integer> originalKeys = new ArrayList<>(this.keys);
        List<Integer> originalValues = new ArrayList<>(this.values);
        List<Node> originalChild = new ArrayList<>(this.child);

        this.keys = new ArrayList<>();
        this.values = new ArrayList<>();
        this.child = new ArrayList<>();

        for (int i = 0; i < originalKeys.size() - 1; i++) {
            if(!((i >= startIndex) && (i <= endIndex))) {
                this.keys.add(originalKeys.get(i));
                this.values.add(originalValues.get(i));
                if (originalChild.size() > 0) {
                    this.child.add(originalChild.get(i));
                }
            }
        }

        if (endIndex < originalChild.size() - 1) {
            if (this.child.size() > 0) {
                this.child.add(originalChild.get(originalChild.size()-1));
            }
        }
    }


}