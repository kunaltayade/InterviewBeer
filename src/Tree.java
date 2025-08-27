
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class Tree {

    class node {
        node right;
        node left;
        int data;

        public node(int newData) {
            left = null;
            right = null;
            data = newData;
        }

    }

    node root;

    public void BinaryTree() {
        root = null;
    }

    /*
     *
     * size of Nodes
     */
    public int size() {
        return (size(root));
    }

    public int size(node newnode) {

        return (1 + size(newnode.left) + size(newnode.right));

    }

    /*
     * max depth
     */
    public int maxdepth() {
        return maxdepth(root);
    }

    public int maxdepth(node basenode) {
        if (basenode == null)
            return 0;
        int leftdepth = maxdepth(basenode.left);
        int rightdepth = maxdepth(basenode.right);
        return (Math.max(leftdepth, rightdepth) + 1);
    }

    /*
     * inorder preoder postorder traversal
     */

    public void inorder() {
        inorder(root);
    }

    public void inorder(node input) {
        if (input == null)
            return;
        inorder(input.left);
        System.out.println(input.data);
        inorder(input.right);
    }

    // --------------------------------------------//
    public void postorder() {
        postorder(root);
    }

    public void postorder(node input) {
        if (input == null)
            return;
        inorder(input.left);
        inorder(input.right);
        System.out.println(input.data);

    }

    // --------------------------------------------//

    public void preorder() {
        preorder(root);
    }

    public void preorder(node input) {
        if (input == null)
            return;
        System.out.println(input.data);
        inorder(input.left);
        inorder(input.right);

    }

    // --------------------------------------------//

    /*
     * if tree are identical
     */

    public boolean sameTree(Tree other) {
        return sameTree(this.root, other.root);
    }

    boolean sameTree(node a, node b) {
        if (a == null && b == null)
            return true;
        else if (a != null && b != null)

            return (a.data == b.data && sameTree(a.left, b.left) && sameTree(a.right, b.right));

        return false;

    }

    // ---------------------------------------------//

    /*
     * if tree is identical
     */

    public boolean symmetricTree() {
        return symmetricTree(root.left, root.right);
    }

    public boolean symmetricTree(node a, node b) {
        if (a == null && b == null)
            return true;
        else if (a != null && b != null && a.data == b.data) {
            return (symmetricTree(a.left, b.right) && symmetricTree(a.right, b.left));
        }
        return false;
    }

    // --------------------------------------------//

    /*
     * print tree level by level , similar to breadth first search , use Queue
     */

    public void levelOrderQueue(node root) {
        Queue q = new LinkedList();
        if (root == null)
            return;
        q.add(root);
        while (!q.isEmpty()) {
            node n = (node) q.remove();
            System.out.print(" " + n.data);
            if (n.left != null)
                q.add(n.left);
            if (n.right != null)
                q.add(n.right);
        }
    }

    // --------------------------------------------//

    /*
     * DFS for tree , Also known as Preorder , Postorder and inorder
     */

    public void DFS(node root) {

        Stack<node> s = new Stack<node>();
        s.add(root);
        while (s.isEmpty() == false) {
            node x = s.pop();
            if (x.right != null)
                s.add(x.right);
            if (x.left != null)
                s.add(x.left);

            System.out.print(" " + x.data);
        }
    }

    // --------------------------------------------//

    /*
     * print all Paths
     */

    public void printAllPath(node root) {

        Stack myPath = new Stack();
       // printallpath(myPath, root);

    }

    private void printAllPaths(Stack<Integer> path, node node) {
        if (node == null) {
            return;
        }

        // choose
        path.push(node.data);

        // goal: leaf node → print the current path
        if (node.left == null && node.right == null) {
            System.out.println(path); // e.g., [1, 2, 5]
        } else {
            // explore
            printAllPaths(path, node.left);
            printAllPaths(path, node.right);
        }

        // un-choose (backtrack)
        path.pop();
    }


    // --------------------------------------------//

    /*
     * convert tree to doubly linklist
     */

    // todo

    // --------------------------------------------//

    /*
     * diameter of tree
     */

    public int diameter(node root) {
        int left = maxdepth(root.left);

        int right = maxdepth(root.right);

        return (1 + left + right);

    }
    // --------------------------------------------//

    /*
     * Print Ancestors of a given node in Binary Tree
     *
     */

    public void searchnode1(node root) {
        int data = 0;
        searchnode(root, data);

    }

    public void searchnode(node current, int data) {
        if (current == null) {
            System.out.println("not found");
        }

        System.out.println(current.data);

        if (current.data < data) {
            searchnode(current.left, data);
        }

        else if (current.data > data) {

            searchnode(current.right, data);
        }
    }

    // --------------------------------------------//

    void findmaxSum(node root) {
        int[] data = new int[1000];
        findmax(root, data, 0);

    }

    public void findmax(node current, int[] data, int index) {
        if (current == null) {
            System.out.println("0");
        }

        else {

            data[index] = current.data;
            if (current.left != null && current.right != null) {
                sumUp(data);
            } else {
                findmax(current.left, data, index);
                findmax(current.right, data, index);
            }
        }
    }
    // --------------------------------------------//

    void sumUp(int[] data) {

        ArrayList<Integer> mylist = new ArrayList<Integer>();

        int sum = 0;
        for (int i = 0; i < data.length; i++) {

            sum = sum + data[i];
        }

        mylist.add(sum);

        Collections.sort(mylist);
        System.out.println(mylist.get(mylist.size() - 1));

    }
    // --------------------------------------------//

    // Construct Binary Tree from given Array

    public node constructBinary(int[] inorder) {

        int low = 0;
        int high = inorder.length - 1;
        constructbin(inorder, low, high);
        return root;
    }
    // --------------------------------------------//

    public node constructbin(int[] input, int low, int high) {
        if (input == null)
            return null;

        int mid = high + low / 2;

        node newroot = new node(input[mid]);

        while (low < high) {

            newroot.left = constructbin(input, 0, mid - 1);

            newroot.right = constructbin(input, mid + 1, high);

        }
        return newroot;

    }
    // --------------------------------------------//

    /*
     * Print Nodes in Top View of Binary Tree
     *
     *
     *
     */

    /*
     *
     * Bottom View of a Binary Tree
     *
     */

    // Construct Binary Tree from given Inorder Traversal

    // Boundary Traversal of binary tree

    /*
     * left traversal , Right traverals , and leaf travesal
     */

    // Construct Full Binary Tree from given preorder and postorder traversals

    // Convert a given tree to its Sum Tree

    // Vertical Sum in a given Binary Tree

    // Find the maximum sum leaf to root path in a Binary Tree
    /*
     * here find all paths and keep track on max sum in arraylist get max no.
     */

    // Iterative preorder traversal
    /*
     *
     * for BFS use Queue , and for DFS use Stack
     *
     * DFS , includes , pre post and in order
     */

    void iterativePreorder(node node) {

        Stack test = new Stack<node>();

        if (node == null) {
            System.out.println("null");
        } else {
            test.push(node);
        }

        while (test != null) {
            node first = (Tree.node) test.pop();
            System.out.println(first.data);

            if (first.right != null) {
                test.push(first.right);
            }

            if (first.left != null) {
                test.push(first.left);
            }

        }
    }

    // --------------------------------------------//

    int getLevelDiff(node node) {
        // Base case
        if (node == null)
            return 0;
        // Difference for root is root's data - difference for
        // left subtree - difference for right subtree
        return (node.data - getLevelDiff(node.left) - getLevelDiff(node.right));
    }

    // --------------------------------------------//

    /*
     * find common ancestor
     */
    node findLca(node root, int p, int q) {
        if (root.data > p && root.data > q) {
            return findLca(root.left, p, q);
        } else if (root.data < p && root.data < q)
            return findLca(root.right, p, q);

        else
            return root;
    }

    // --------------------------------------------//

    // distance between 2 nodes

    // Dist(n1, n2) = Dist(root, n1) + Dist(root, n2) - 2*Dist(root, lca)

    /*
     * print all the paths at given distnce form leaf node.
     *
     */

    void printpath(int[] data, int start, node root) {

        printpathall(data, 0, root);
    }

    void printpathall(int[] data, int start, node root) {

        if (root == null) {
            System.out.println("no");
        }
        data[start] = root.data;
        start++;

        if (root.left == null && root.right == null) {
            String out = printdata(data);

        } else {

            printpathall(data, start, root.left);

        }

    }

    String printdata(int[] data) {
        int target = 0;
        int distance = 3;
        int reruslt = 0;
        for (int i = 0; i < data.length; i++) {
            if (data[i] == target) {
                reruslt = data[i - 3];
            }
        }
        return reruslt + "";

    }

    // --------------------------------------------//
    // --------------------------------------------//
    // --------------------------------------------//

    // Print a Binary Tree in Vertical Order | Set 1

    /*
     *
     * // is sibling , if both the nodes have same parent
     *
     *
     */

    boolean isSibling(node node, node a, node b) {
        // Base case
        if (node == null)
            return false;

        return ((node.left == a && node.right == b) || (node.left == b && node.right == a) || isSibling(node.left, a, b)
                || isSibling(node.right, a, b));
    }

    int getletvel(node input) {
        int i = getLevelWRTtoRoot(root, input);
        return i;

    }

    // get the level recursively
    /* To get level of node in a binary tree */

    public static int getLevelOfNode(node root, int key, int level) {
        if (root == null)
            return 0;
        if (root.data == key)
            return level;
        int result = getLevelOfNode(root.left, key, level + 1);
        if (result != 0) {
            // If found in left subtree , return
            return result;
        }
        result = getLevelOfNode(root.right, key, level + 1);
        return result;
    }

    // get the level
    public int getLevelWRTtoRoot(node root, node input) {
        int counter = 1;
        if (root.data == input.data)
            return 1;
        else {
            if (root.data < input.data) {
                counter++;
                getLevelWRTtoRoot(root.left, input);
            } else if (root.data < input.data) {
                counter++;
                getLevelWRTtoRoot(root.right, input);
            }
        }
        return counter;
    }

    // get if the things are cousins

    boolean isCousin(node node, node a, node b) {
        // 1. The two Nodes should be on the same level
        // in the binary tree.
        // 2. The two Nodes should not be siblings (means
        // that they should not have the same parent
        // Node).
        return ((getLevelWRTtoRoot(node, a) == getLevelWRTtoRoot(node, b)) && (!isSibling(node, a, b)));
    }
    // --------------------------------------------//
    // --------------------------------------------//
    // --------------------------------------------//

    /*
     * Remove the half nodes
     */

    node RemoveHalfNodes(node node) {
        if (node == null)
            return null;

        node.left = RemoveHalfNodes(node.left);
        node.right = RemoveHalfNodes(node.right);

        if (node.left == null && node.right == null)
            return node;

        /*
         * if current nodes is a half node with left child NULL left, then it's right
         * child is returned and replaces it in the given tree
         */
        if (node.left == null) {
            node new_root = node.right;
            return new_root;
        }

        /*
         * if current nodes is a half node with right child NULL right, then it's right
         * child is returned and replaces it in the given tree
         */
        if (node.right == null) {
            node new_root = node.left;
            return new_root;
        }

        return node;
    }

    /*
     *
     * if tree is full tree or not
     */

    boolean isFulltree(node node) {

        if (node == null) {
            return true;
        }

        if (node.left == null && node.right == null) {
            return true;
        }

        if ((node.left != null) && (node.right != null))

            return (isFulltree(root.left) && isFulltree(root.right));

        return false;
    }

    /*
     * sum of all left side of data
     */

    public static double sum(node head) {
        double mySum, leftSum, rightSum;

        if (head == null) {
            mySum = 0; // Solution for the base case

            return mySum; // Return solution
        }

        else {
            leftSum = sum(head.left); // Solve smaller problem 1
            rightSum = sum(head.right); // Solve smaller problem 2
            mySum = head.data + leftSum + rightSum;
            return mySum; // Return solution
        }
    }

    /*
     * serialize do BFS + preorder traversal
     */

    public String serialize(node root) {
        if (root == null) {
            return "";
        }

        StringBuilder sb = new StringBuilder();

        LinkedList<node> queue = new LinkedList<node>();

        queue.add(root);
        while (!queue.isEmpty()) {
            node t = queue.poll();
            if (t != null) {
                sb.append(String.valueOf(t.data) + ",");
                queue.add(t.left);
                queue.add(t.right);
            } else {
                sb.append("#,");
            }
        }

        sb.deleteCharAt(sb.length() - 1);
        System.out.println(sb.toString());
        return sb.toString();
    }

    /*
     * Deserialize the Data
     *
     */

    public node deserialize(String data) {
        if (data == null || data.length() == 0)
            return null;

        String[] arr = data.split(",");
        node root = new node(Integer.parseInt(arr[0]));

        LinkedList<node> queue = new LinkedList<node>();
        queue.add(root);

        int i = 1;
        while (!queue.isEmpty()) {
            node t = queue.poll();

            if (t == null)
                continue;

            if (!arr[i].equals("#")) {
                t.left = new node(Integer.parseInt(arr[i]));
                queue.offer(t.left);

            } else {
                t.left = null;
                queue.offer(null);
            }
            i++;

            if (!arr[i].equals("#")) {
                t.right = new node(Integer.parseInt(arr[i]));
                queue.offer(t.right);

            } else {
                t.right = null;
                queue.offer(null);
            }
            i++;
        }

        return root;
    }

    public static void main(String args[]) {

    }
}
