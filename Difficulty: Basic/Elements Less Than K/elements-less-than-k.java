import java.util.*;

class Solution {
    public ArrayList<Integer> elementsLessThanK(int[] arr, int k) {
        // code here
        ArrayList<Integer> result = new ArrayList<>();
        for(int i = 0;i < arr.length;i++){
            if(arr[i] < k){
                result.add(arr[i]);
            }
        }
        return result;
    }
}