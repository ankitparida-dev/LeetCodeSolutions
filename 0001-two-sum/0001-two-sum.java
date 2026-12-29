class Solution {
    public int[] twoSum(int[] nums, int target) {
       int arr[]=new int[]{-1,-1};
       HashMap <Integer,Integer> map=new HashMap<>();
       int n=nums.length;
       for(int i=0;i<n;i++){
        int diff=target-nums[i];
        if(map.containsKey(diff)){
            arr[0]=map.get(diff);
            arr[1]=i;
        }
        map.put(nums[i],i);
       }
       return arr;
    }
}