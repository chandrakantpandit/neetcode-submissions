class Solution:
    def findMin(self, nums: List[int]) -> int:
        ans =float("inf")

        for n in nums:
            ans = min(ans,n)
        
        return ans
        
        