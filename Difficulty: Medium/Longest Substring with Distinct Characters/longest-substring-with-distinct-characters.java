class Solution {
  public int longestUniqueSubstr(String s) {
    // code here
    int n = s.length();
    int res = 0, l = 0, r = 0;
    HashMap<Character, Boolean> hm2 = new HashMap<>();
    while (r < n) {
      while (hm2.getOrDefault(s.charAt(r), false) == true) {
        hm2.put(s.charAt(l), false);
        l++;
      }
      hm2.put(s.charAt(r), true);
      int len = r - l + 1;
      if (len > res)
        res = len;
      r++;
    }
    return res;
  }
}