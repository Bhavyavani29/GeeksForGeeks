class Solution {
    public int minValueToBalance(List<Integer> arr) {
        // code here
        int n = arr.size();
        int lSum = 0, rSum = 0, diff = 0;
        for(int i = 0;i < n/2;i++){
            lSum += arr.get(i);
        }
        for(int i = n/2;i < n;i++){
            rSum += arr.get(i);
        }
        diff = Math.abs(lSum - rSum);
        return diff;
    }
};