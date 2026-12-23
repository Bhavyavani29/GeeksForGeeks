class Solution {
    public boolean isLuckyOrNot(int n) {
        // code here
        String s = String.valueOf(n);
        HashSet <Long> hs = new HashSet<>();
        int N = s.length();
        for(int i = 0;i < N;i++){
            long product = 1;
            for(int j = i;j < N;j++){
                int num = s.charAt(j) - '0';
                product = product * num;
                if(hs.contains(product))
                    return false;
                hs.add(product);
            }
        }
        return true;
    }
}