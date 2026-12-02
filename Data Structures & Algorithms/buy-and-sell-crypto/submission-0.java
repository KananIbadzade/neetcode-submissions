class Solution {
    public int maxProfit(int[] prices) {
        int best =0;

        for (int i=0; i<prices.length-1; i++) 
        {
            int j=i+1;

            while(j < prices.length && prices[i] < prices[j]) 
            {
               
                int diff = prices[j] - prices[i];

                if (best < diff) 
                {
                    best = diff;
                }

                j++;
            }
        } 

        return best;
    }
}
