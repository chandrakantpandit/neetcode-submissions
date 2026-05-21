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
            if target==row[0] or target ==row[len(row)-1]:
                return True
            if row[0]<target<row[len(row)-1]:
                found = bin_search(row,target)
                if found:
                    return True
        return False