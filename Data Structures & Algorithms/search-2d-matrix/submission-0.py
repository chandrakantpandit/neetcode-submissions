class Solution:
    def searchMatrix(self, matrix: List[List[int]], target: int) -> bool:
        def bin_search(nums,target):
            l,r=0,len(nums)-1

            while l<=r:
                m=(l+r)//2

                if nums[m]==target:
                    return True
                elif nums[m]<target:
                    l=m+1
                else:
                    r=m-1
            return False

        for row in matrix:
            found = bin_search(row,target)
            if found:
                return True
        return False