class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        int min = Integer.MAX_VALUE, max=Integer.MIN_VALUE;

        for(int num:nums){
            if(num<min){
                min = num;
            }
            
            if (num>max){
                max = num;
            }
            set.add(num);
        }

        int count=0;
        for(int i=min;i<=max;i++){
            int curr=0;
            while(i<=max && set.contains(i)){
                i++;
                curr++;
            }
            count = Math.max(count,curr);
        }
        return count;
        
    }
}
