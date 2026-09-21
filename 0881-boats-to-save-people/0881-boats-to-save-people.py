class Solution:
    def numRescueBoats(self, people: list[int], limit: int) -> int:
        people.sort()

        count=0
        l=0
        r=len(people)-1
        while l<=r:
            space=limit-people[r]
            r-=1
            count+=1
            if l<=r and space>=people[l]:
                l+=1
        return count