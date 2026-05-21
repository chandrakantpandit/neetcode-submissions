class Solution:
    def minEatingSpeed(self, piles: List[int], h: int) -> int:
        def cal_hours(k):
            hours=0
            for b in piles:
                if(b<=k):
                    hours +=1
                else:
                    hours+=math.ceil(b/k)
            return hours
        
        l,r=1,max(piles)

        while l<=r:
            mid=(l+r)//2
            if cal_hours(mid) <=h:
                r=mid-1
            else:
                l = mid+1
        return l
