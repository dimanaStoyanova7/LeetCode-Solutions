class Solution {
    public int coinChange(int[] coins, int amount) {
        int[] dp = new int[amount+1];
        //dp[i] shows min number of coins that can be used to represent amount
        //dp[i] = 1 + math.min(dp[a-c]) for each c<=a
        dp[0] = 0;
        for(int i = 1; i <= amount; i++){
            int min = amount;
            for(int j=0; j<coins.length; j++){
                int coin = coins[j];
                if(coin<=i){
                    min = Math.min(min, dp[i-coin]);
                }           
            }
            dp[i] = 1 + min;
        }
        return (dp[amount]==amount+1)? -1 : dp[amount];
    }
}