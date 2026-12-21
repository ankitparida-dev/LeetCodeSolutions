class Solution {
    public int jump(int[] nums) {
       int left=0,right=0;
       int jumps=0;
       while(right<nums.length-1){
        int maxIndex=0;
        for(int i=left;i<=right;i++){
            maxIndex=Math.max(maxIndex,i+nums[i]);
        }
        jumps++;
        left=right+1;
        right=maxIndex;
       }
       return jumps;
    }
}