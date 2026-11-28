class Solution {
    public int findNumbers(int[] nums) {
        int count=0;
        for(int ele:nums){
            if(even(ele)){
                count++;
            }
        }
        return count;
}
 static int linearSearch(int[] arr, int target, int start, int end){
        if(end>arr.length || start<0 || start>arr.length || end<0){
            return Integer.MAX_VALUE;
        }
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]==target){
                return i;
            }

        }
        return -1;
 }
 static int minsearch(int[] arr){
        int minn =Integer.MAX_VALUE;
        for(int ele:arr){
            if(ele<minn) {
                minn = ele;
            }
        }
        return minn;

 }
 static boolean even(int num){
        int numberofDigits=digits(num);
        if(numberofDigits %2==0){
            return true;
        }
        return false;
 }
 static int digits(int num){
        int coutn=0;
        while(num>0){
            num=num/10;
            coutn++;
        }
        return coutn;
    }
}