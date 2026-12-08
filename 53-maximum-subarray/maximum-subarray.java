class Solution {
    public int maxSubArray(int[] nums) {
        int bestEnding = nums[0];
        int ans = nums[0];
        for(int i = 1 ; i < nums.length ; i++){
            int result1 = bestEnding + nums[i];
            int result2 = nums[i];
            bestEnding = Math.max(result1,result2);
            ans = Math.max(ans, bestEnding);
        }
        return ans;
        
    }
}