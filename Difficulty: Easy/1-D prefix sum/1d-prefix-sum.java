class Solution {
  public ArrayList<Integer> prefSum(int[] arr) {
    // code here
    ArrayList<Integer> li = new ArrayList<>();
    int n = arr.length;
    int[] prefixArray = new int[n];
    prefixArray[0] = arr[0];
    for (int i = 1; i < arr.length; i++) {
      prefixArray[i] = prefixArray[i - 1] + arr[i];
    }
    for (int num : prefixArray) {
      li.add(num);
    }
    return li;
  }
}