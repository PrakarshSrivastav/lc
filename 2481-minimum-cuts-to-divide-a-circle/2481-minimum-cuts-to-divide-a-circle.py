class Solution:
    def numberOfCuts(self, n: int) -> int:
        count=0
        if n==1:
            count=0
        elif n%2==0:
            count=n//2
        else:
            count=n
        return count
