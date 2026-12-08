class Solution {
    public int[] searchRange(int[] nums, int target) {
        int[] arr={-1,-1};
        int x= binSearch(nums, target, true);
        int y= binSearch(nums, target, false);
        arr[0]=x;
        arr[1]=y;
        return arr;    
    }
    public int binSearch(int[] arr, int target, boolean firsty){
        int ans=-1;
        int l=0;
        int r=arr.length-1;

        while(l<=r){
            int mid=l+(r-l)/2;
            if(target>arr[mid]){
                l=mid+1;
            }else if(target<arr[mid]){
                r=mid-1;
            }else{
                ans=mid;
                if(firsty){
                    r=mid-1;
                }else{
                    l=mid+1;
                }
            }
        }
        return ans;
    }
}