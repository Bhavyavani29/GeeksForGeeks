class Solution {
  public int minOperation(int n) {
    // code here
    int dp[] = new int[n + 1];
    Arrays.fill(dp, Integer.MAX_VALUE);
    dp[1] = 1;
    for (int i = 2; i <= n; i++) {
      dp[i] = Math.min(dp[i - 1] + 1,
                       i / 2 * 2 == i ? dp[i / 2] + 1 : Integer.MAX_VALUE);
    }
    return dp[n];
  }
}