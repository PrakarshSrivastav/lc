class Solution:
    def scoreOfString(self, s: str) -> int:
        totalscore=0
        for c in range(1,len(s)):
            totalscore+=abs(ord(s[c])-ord(s[c-1]))
        return totalscore
