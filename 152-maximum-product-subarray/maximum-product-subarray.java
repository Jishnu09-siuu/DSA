class Solution {
    public int maxProduct(int[] nums) {
        int ans = nums[0];
        int minEnding = nums[0];
        int maxEnding = nums[0];
        for(int i = 1 ; i < nums.length ; i++){
            int result1 = minEnding*nums[i];
            int result2 = maxEnding*nums[i];
            int result3 = nums[i];
            minEnding = Math.min(result3,Math.min(result1,result2));
            maxEnding = Math.max(result3,Math.max(result1,result2));
            ans = Math.max(ans,maxEnding);
        }
        return ans ;
    }
}