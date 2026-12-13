class Solution {
  public int nthPosition(int n) {
    // code here
    int position = 1;
    while (position <= n) {
      position *= 2;
    }
    return position / 2;
  }
}