class Solution {
    public int maxTripletProduct(int[] arr) {
        // code here
        int n = arr.length;
        Arrays.sort(arr);
        int a = arr[0] * arr[1] * arr[n - 1];
        int b = arr[n - 3] * arr[n - 2] * arr[n - 1];
        return Math.max(a,b);
    }
};