class Solution {
  public int noOfDigits(int n) {
    // code here
    if (n == 1) {
      return 1;
    }
    double phi = (1 + Math.sqrt(5)) / 2.0;
    double digits = n * Math.log10(phi) - Math.log10(Math.sqrt(5));
    return (int)Math.floor(digits) + 1;
  }
}