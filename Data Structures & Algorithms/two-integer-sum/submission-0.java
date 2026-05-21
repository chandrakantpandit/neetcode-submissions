class Solution {
    public int[] twoSum(int[] nums, int target) {
        int[] ans = new int[2];
        int n = nums.length;
        Map<Integer,Integer> map = new HashMap<>();

        for (int i = 0; i<n;i++){
            int a=nums[i];
            int b = target-a;
            if(map.containsKey(b)){
                ans[0] = map.get(b);
                ans[1]  = i;                
            }
            map.put(a,i);
                
        }

        return ans;
        
    }
}
