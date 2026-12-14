class Solution {
    public int longestGoodSubsequence(int[] nums) {
        int n= nums.length;
        if(n==0){
            return 0;
        }
        int[] dp = new int[n];
        for(int i=0; i<n; i++){
            dp[i] = 1;
        }
        int ans= 1;
        for(int i=0; i<n; i++){
            for(int j=0; j<i; j++){
                int diff= i-j;
                if(isPrime(diff)){
                    dp[i] =Math.max(dp[i], dp[j]+1);
                }
            }
            ans = Math.max(dp[i], ans);
        }
        return ans;
    }
    public boolean isPrime(int num){
        if(num<=1){
            return false;
        }
        for(int i=2; i*i<= num; i++){
            if(num % i == 0){
                return false;
            }
        }
        return true;
    }
}
