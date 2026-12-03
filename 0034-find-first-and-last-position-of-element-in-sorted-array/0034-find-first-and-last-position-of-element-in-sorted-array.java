class Solution {
    public int[] searchRange(int[] nums, int target) {
        int[] ans={-1,-1};
        int start=binSearch(nums, target,true);
        int end=binSearch(nums, target,false);


        ans[0]=start;
        ans[1]=end;
        return ans;
    }


    public int binSearch(int[] nums, int target, boolean firstIndex){
        int ans=-1;
        int l=0;
        int r=nums.length-1;
        while(l<=r){
            int mid=l+(r-l)/2;
            if(target>nums[mid]){
                l=mid+1;
            }else if(target<nums[mid]){
                r=mid-1;
            }else{
                ans=mid;
                if(firstIndex){
                    r=mid-1;
                }else{
                    l=mid+1;
                }
            }
        }
        return ans;
    }
}