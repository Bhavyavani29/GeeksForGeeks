class Solution {
  public List<Integer> findDuplicates(int[] arr) {
    // code here
    List<Integer> result = new ArrayList<>();
    HashMap<Integer, Integer> hm = new HashMap<>();
    for (int num : arr) {
      hm.put(num, hm.getOrDefault(num, 0) + 1);
    }
    for (int num : arr) {
      if (hm.get(num) > 1) {
        result.add(num);
        hm.put(num, 0);
      }
    }
    if (result.isEmpty()) {
      result.add(-1);
    }
    return result;
  }
}