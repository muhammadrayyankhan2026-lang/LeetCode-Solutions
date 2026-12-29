class Solution {
    public int maxProfit(int[] prices) {
        
        int n=prices.length;
        int buyp=prices[0];
        int sellp;
        int maxp=0;
        for(int i=1;i<n;i++)
        {
            sellp=prices[i];
            int h=sellp-buyp;
            buyp=Math.min(buyp,prices[i]);
            maxp=Math.max(h,maxp);
        }
        return maxp;
    }
}