class Solution {
    public int hammingWeight(int num) {
        int ans = 0;
        
        while (num != 0){
            num &=num-1;
            ans++;
        }

        return ans;
        
    }
}
