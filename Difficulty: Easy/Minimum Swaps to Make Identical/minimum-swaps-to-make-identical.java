class Solution {
  public int minSwaps(String s1, String s2) {
    // code here
    int count1 = 0;
    int count2 = 0;
    for (int i = 0; i < s1.length(); i++) {
      if (s1.charAt(i) == '0' && s2.charAt(i) == '1') {
        count1++;
      }
      if (s1.charAt(i) == '1' && s2.charAt(i) == '0') {
        count2++;
      }
    }
    int res = (count1 / 2) + (count2 / 2);
    if (count1 % 2 == 0 && count2 % 2 == 0) {
      return res;
    } else if ((count1 + count2) % 2 == 0) {
      return res + 2;
    }
    return -1;
  }
}