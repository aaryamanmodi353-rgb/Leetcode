class Solution {

    int dp[];

    public int fibonacci(int n, int dp[]){

        if(n == 0 || n == 1){
            return n;
        }
        if(dp[n] != -1){
            return dp[n];
        }

        return dp[n] = fibonacci(n - 1, dp) + fibonacci(n - 2, dp);

    }
    public int fib(int n) {
       
       dp = new int[n + 1];


        Arrays.fill(dp, -1);

        return fibonacci(n, dp);
        
    }
}