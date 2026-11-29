class Solution {

    int dp[][];

    public int buyandsellStocks(int prices[], int i, int n, int k, int dp[][]){

        if(i == n){
            return 0;
        }

        if(k == 0){
            return 0;
        }

        if(dp[i][k] != -1){
            return dp[i][k];
        }

        if(k == 2){
            
            int buystocks = buyandsellStocks(prices, i + 1, n, k - 1, dp) - prices[i];
            int nottobuystocks = buyandsellStocks(prices, i + 1, n, k, dp);

            return dp[i][k] = Math.max(buystocks, nottobuystocks);

        }

        else{

            int sellStocks = buyandsellStocks(prices, i + 1, n, k - 1, dp) + prices[i];
            int nottosellstocks = buyandsellStocks(prices, i + 1, n, k , dp);
            return dp[i][k] = Math.max(sellStocks, nottosellstocks);
         
    

        }
        


    }
    public int maxProfit(int[] prices) {

        int n = prices.length;

        int k = 2;

    

        dp = new int[n + 1][k + 1];

     for(int row[] : dp){

        Arrays.fill(row, -1);
     }
        

        return buyandsellStocks(prices, 0, n, k, dp);

    
        
    }
}