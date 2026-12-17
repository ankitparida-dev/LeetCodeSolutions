class Solution {
    public int maxProfit(int[] prices) {
        int ans=0;
        int min=prices[0];
        for(int i=1;i<prices.length;i++){
           int cost=prices[i]-min;
           ans=Math.max(cost,ans);
           min=Math.min(min,prices[i]);
        }
        return ans;
    }
}