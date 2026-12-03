class Solution {
    public int rob(int[] nums) {
        // dp[0] = nums[0];
        // dp[1] = nums[1];
        // dp [i] = Math.max(nums[i]+dp[i-2], nums[i-1])
        int n = nums.length;
        if(n==1) return nums[0];
        if(n==2) return Math.max(nums[0],nums[1]);
        int[] dp = new int[n];
        dp[0] = nums[0];
        dp[1] = Math.max(nums[0],nums[1]);
        int max = dp[1];
        for(int i=2; i<n; i++){
            dp[i] =  Math.max(nums[i]+dp[i-2], dp[i-1]);
            max = Math.max(max, dp[i]);
        }
        return max;
    }
}