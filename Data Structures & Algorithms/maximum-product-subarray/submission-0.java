class Solution {
    public int maxProduct(int[] nums) {
        int res=nums[0];
        int currmax=1, currmin=1;
        for(int n:nums){
            int curr=currmax*n;
            currmax=Math.max(Math.max(n*currmax,n*currmin),n);
            currmin=Math.min(Math.min(curr,n*currmin),n);
            res=Math.max(res,currmax);
        }
        return res;
    }
}
