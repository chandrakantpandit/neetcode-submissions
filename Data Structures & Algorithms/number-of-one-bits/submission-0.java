class Solution {
    public int hammingWeight(int num) {
        int ans = 0;
        
        while (num>0){
            ans += (num & 1);
            num=num>>1;
        }

        return ans;
        
    }
}
