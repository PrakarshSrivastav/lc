class Solution:
    def maxSubArray(self, nums: list[int]) -> int:
        ssumm=nums[0]
        cursumm=0
        for num in nums:
            if cursumm<0:
                cursumm=0
            cursumm+=num
            ssumm=max(ssumm,cursumm)
        return ssumm
