class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        int i = 0, j = 0;
        Deque<Integer> temp = new LinkedList<>();
        int[] ans = new int[n-k+1];

        int idx = 0;
        while(j<n){
            int val = nums[j];
            
            while(!temp.isEmpty() && temp.peekLast() <val){
                temp.removeLast();
            }
            temp.addLast(val);

            if(j-i+1 < k){
                j++;
            }else if (j-i+1 == k){
                ans[idx++] = temp.peekFirst();

                if(nums[i] == temp.peekFirst()){
                    temp.removeFirst();
                }
                j++;
                i++;
            }
        }

        return ans;

    }
}
