class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for(int num:nums){
            set.add(num);
        }
        int ans = 0;
        
        for (int num:set){
            if(!set.contains(num-1)){
                int cur = 1;
                while(set.contains(num+cur)){
                    cur++;
                }
                ans=Math.max(ans,cur);
            }
        }
        return ans;
    }
}
