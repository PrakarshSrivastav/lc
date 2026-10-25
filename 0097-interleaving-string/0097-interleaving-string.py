class Solution:
    def isInterleave(self, s1: str, s2: str, s3: str) -> bool:
        dp=[[0 for j in range(len(s2)+1)] for i in range(len(s1)+1)]
        dp[len(s1)][len(s2)]=1
        

        if len(s1)+len(s2)!=len(s3):
            return False
        

        for i in range(len(s1),-1,-1):
            for j in range(len(s2),-1,-1):
                if i<len(s1) and s1[i]==s3[i+j] and dp[i+1][j]:
                    dp[i][j]=1
                if j<len(s2) and s2[j]==s3[i+j] and dp[i][j+1]:
                    dp[i][j]=1
        if dp[0][0]==1:
            return True
        return False