class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int s=0;
        int e=0;
        int minlen=Integer.MAX_VALUE;int sum=0;
        while(e<nums.length){
             sum+=nums[e];
             while(sum>=target){
                minlen=Math.min(minlen,e-s+1);
                sum-=nums[s];
                s=s+1;
             }
             e++;
        }
        if(minlen==Integer.MAX_VALUE) return 0;
        return minlen;
    }
}