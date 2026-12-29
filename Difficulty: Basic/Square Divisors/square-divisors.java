class Solution {
  public int squareFactor(int n) {
    // code here
    int sum = 0;
    for (long i = 1; i <= (int)Math.sqrt(n); i++) {
      if (n % (i * i) == 0)
        sum++;
    }
    return sum;
  }
}