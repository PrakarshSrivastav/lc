class Solution {
    public int maximumWealth(int[][] accounts) {
        int maxx=Integer.MIN_VALUE;

        for(int[] person:accounts){
            int sum=0;
            for(int mon:person){
                sum+=mon;
            }
            if(sum>maxx){
                maxx=sum;
            }
        }
        return maxx;
    }
}