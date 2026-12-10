/* Structure of a Binary Search Tree node
class Node {
    int data;
    Node left, right;

    public Node(int val)
    {
        data = val;
        left = right = null;
    }
} */

class Solution {
  public ArrayList<Integer> merge(Node r1, Node r2) {
    // code here
    ArrayList<Integer> sortedList = new ArrayList<>();
    inOrderTraversal(r1, sortedList);
    inOrderTraversal(r2, sortedList);
    sortedList.sort(Integer::compareTo);
    return sortedList;
  }

  private void inOrderTraversal(Node root, ArrayList<Integer> sortedList) {
    if (root == null)
      return;
    inOrderTraversal(root.left, sortedList);
    sortedList.add(root.data);
    inOrderTraversal(root.right, sortedList);
  }
}