class Solution {
    public int maxProfit(int[] prices) {
       int ans=0;
       int min=prices[0];
       for(int num:prices){
        int cost=num-min;
        ans=Math.max(ans,cost);
        min=Math.min(min,num);
       }
       return ans;
    }
}