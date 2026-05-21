class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for(int num:nums){
            set.add(num);
        }
        int ans = 0;
        
        for (int i=0;i<nums.length;i++){
            int x = nums[i];
            int cur = 0;
            while(set.contains(x)){
                cur++;
                x++;
            }
            ans=Math.max(ans,cur);
        }
        return ans;
    }
}
