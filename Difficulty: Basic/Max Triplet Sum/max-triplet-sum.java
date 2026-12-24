class Solution {
    public int maxTripletSum(List<Integer> arr) {
        // Code Here
        int n = arr.size();
        Collections.sort(arr);
        int sum = arr.get(n - 1) + arr.get(n - 2) + arr.get(n - 3);
        return sum;
    }
}
