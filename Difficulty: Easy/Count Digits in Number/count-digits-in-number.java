class Solution {
    public int countDigits(int n) {
        // Code here
        int count = 1;
        while(n / 10 != 0){
            count++;
            n = n / 10;
        }
        return count;
    }
}