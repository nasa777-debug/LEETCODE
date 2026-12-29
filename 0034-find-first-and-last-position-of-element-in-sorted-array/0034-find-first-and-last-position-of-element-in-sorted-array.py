class Solution:
    def searchRange(self, nums: List[int], target: int) -> List[int]:
        l=[]
        if target not in nums:
            l=[-1,-1]
            return l
        else:
            l=[nums.index(target)]
            for i in range(len(nums)-1,-1,-1):
                if nums[i]==target:
                    l+=[i]
                    break
            return l