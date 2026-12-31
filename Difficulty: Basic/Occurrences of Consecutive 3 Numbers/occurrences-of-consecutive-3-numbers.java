class Solution {
  public int specialIntegers(int[] arr) {
    // code here
    HashSet<Integer> hs = new HashSet<>();
    for (int num : arr)
      hs.add(num);
    int count = 0;
    for (int num : hs) {
      if (hs.contains(num - 1) && hs.contains(num + 1))
        count++;
    }
    return count;
  }
}