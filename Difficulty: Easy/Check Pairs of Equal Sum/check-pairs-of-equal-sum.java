class Solution {
    public boolean findPairs(int arr[]) {
        Map<Integer, int[]> map = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                int sum = arr[i] + arr[j];
                if (map.containsKey(sum)) {
                    int[] prev = map.get(sum);
                    if (prev[0] != i && prev[0] != j && prev[1] != i && prev[1] != j) {
                        return true;
                    }
                } 
                else {
                    map.put(sum, new int[]{i, j});
                }
            }
        }
        return false;
    }
}
