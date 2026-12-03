/*
class Node {
    int data;
    Node left;
    Node right;

    Node(int val) {
        data = val;
        left = right = null;
    }
}
*/

class Solution {
  public ArrayList<Integer> getSortedOrder(Node root) {
    // Code here
    ArrayList<Integer> al = new ArrayList<>();
    bst(root, al);
    return al;
  }
  public void bst(Node root, ArrayList<Integer> al) {
    if (root == null)
      return;
    bst(root.left, al);
    al.add(root.data);
    bst(root.right, al);
  }
}