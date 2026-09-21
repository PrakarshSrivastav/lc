class Solution:
    def swap(self, s, l,r):
        tmp=s[l]
        s[l]=s[r]
        s[r]=tmp
    def reverseString(self, s: list[str]) -> None:
        """
        Do not return anything, modify s in-place instead.
        """
        l=0
        r=len(s)-1
        while(l<r):
            self.swap(s, l, r)
            l+=1
            r-=1
        