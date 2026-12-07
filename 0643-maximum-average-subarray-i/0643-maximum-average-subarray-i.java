class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int s=0;
        int e=0;int sum=0;
        int maxsum=Integer.MIN_VALUE;
        while(e<nums.length){
            sum+=nums[e];
           if(e-s+1==k){
            if(sum>maxsum){
            maxsum=sum;
            }
           sum-=nums[s];
           s++;
           }
           e++;
        }
        return (double)maxsum/k;
    }
}