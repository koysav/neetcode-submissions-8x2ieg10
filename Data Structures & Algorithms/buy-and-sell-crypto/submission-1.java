class Solution {
    public int maxProfit(int[] prices) {
            int minPrice = Integer.MAX_VALUE;
        int maxProfit = 0;
        for(int price : prices){
            minPrice = Math.min(minPrice, price); //7
            int currentProfit = price - minPrice;  //7-7
            maxProfit = Math.max(maxProfit, currentProfit);
        } 
        return maxProfit;
    }
}
