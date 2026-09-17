class Solution:
    def findMaxConsecutiveOnes(self, nums: list[int]) -> int:
        maxcount=0
        loccount=0
        for num in nums:
            
            if num==1:
                loccount+=1
            else:
                loccount=0
            maxcount=max(maxcount,loccount)
        return maxcount
