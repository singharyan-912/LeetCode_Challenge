class Solution {
    public int subarraySum(int[] nums, int k) {
       int []ps=new int[nums.length];
       ps[0]=nums[0];
       for(int i=1;i<nums.length;i++){
         ps[i]=nums[i]+ps[i-1];
       }
       HashMap<Integer,Integer> map=new HashMap<>();
       map.put(0,1);
       int count=0;
       for(int i=0;i<nums.length;i++){
         
           if(map.containsKey(ps[i]-k)){
             count+=map.get(ps[i]-k);
           }
           map.put(ps[i],map.getOrDefault(ps[i],0)+1);
       }
       return count;

    }
}