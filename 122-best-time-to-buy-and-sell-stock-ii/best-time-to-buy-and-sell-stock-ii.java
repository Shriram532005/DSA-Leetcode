class Solution {
    public int maxProfit(int[] prices) {
       int profit = 0;
        int  buy = 0;
        int sell = 0;
       
        for (int i = 0; i < prices.length-1; i++) {
           
            if (prices[i+1] > prices[i]) {
                sell = i + 1;
            
            }
             if(prices[i] > prices[i+1]){
                 profit += (prices[sell] - prices[buy]);
                
             buy = i + 1;
                 sell = i + 1;
              
                 
            }
            
            
            
        }
        profit += prices[sell] - prices[buy];
       
        return profit;
    }
}