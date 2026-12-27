class Solution {
    public int subarraySum(int[] nums, int k) {
        int sol=0, sum=0;
        Map<Integer,Integer> pre=new HashMap<>();
        pre.put(0,1);
        for(int n:nums){
            sum+=n;
            int dif=sum-k;
            sol+=pre.getOrDefault(dif,0);
            pre.put(sum,pre.getOrDefault(sum,0)+1);
        }
        return sol;
    }
}