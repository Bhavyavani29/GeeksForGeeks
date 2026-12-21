class Solution {
  boolean isDigitSumPalindrome(int n) {
    // code here
    int sum = 0;
    while (n != 0) {
      int digit = n % 10;
      sum += digit;
      n = n / 10;
    }
    int target = sum;
    int rev = 0;
    while (sum > 0) {
      int d = sum % 10;
      rev = rev * 10 + d;
      sum /= 10;
    }
    return target == rev;
  }
}