class Solution {
    public int maxProfit(int[] prices) {
       int ans=0;
       int min=prices[0];
       for(int i=1;i<prices.length;i++){
        if(prices[i]<prices[i-1]){
            min=prices[i];
        }
        else{
            ans+=prices[i]-prices[i-1];
        }
       }
       return ans;
    }
}