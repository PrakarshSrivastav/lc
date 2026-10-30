class Solution:
    def searchMatrix(self, matrix: list[list[int]], target: int) -> bool:
        totrows=len(matrix)
        totcols=len(matrix[0])

        top=0
        bottom=totrows-1

        while top<=bottom:
            row=(top+bottom)//2
            if target>matrix[row][-1]:
                top=row+1
            elif target<matrix[row][0]:
                bottom=row-1
            else:
                break
        
        row=(top+bottom)//2
        if not(top<=bottom):
            return False
        l=0
        r=totcols-1

        while l<=r:
            mid=(l+r)//2

            if target>matrix[row][mid]:
                l=mid+1
            elif target<matrix[row][mid]:
                r=mid-1
            else:
                return True
        return False
