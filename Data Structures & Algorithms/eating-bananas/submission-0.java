class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int min =0, max =0, res =0;
        
        for(int num : piles){
            min = Math.min(min, num);
            max = Math.max(max, num);

        }

        int left =1 , right = max;

        while(left <= right){
            int mid = left + (right-left)/2;
            double val = calcHours(piles,mid);
            if(val <= h){
                res = mid;
                right = mid-1;
            }else{
                left = mid +1;
            }
        }
        return res;

    }

    private double calcHours(int[] piles, int k){
        double ans = 0;
        for(int num : piles){
            if(num <=k){
                ans++;
            }else
            ans = ans + Math.ceil((double)num/k);
        }
        return ans;
    }
}
