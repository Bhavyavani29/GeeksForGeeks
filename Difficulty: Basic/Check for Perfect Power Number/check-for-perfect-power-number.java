class Solution {
  public boolean checkPower(int n) {
    // code here
    if (n == 1)
      return true;
    for (int i = 2; i <= Math.sqrt(n); i++) {
      int m = 1;
      if (n % i == 0) {
        for (int j = 1; j <= n / 2; j++) {
          m *= i;
          if (m == n)
            return true;
        }
      }
    }
    return false;
  }
};