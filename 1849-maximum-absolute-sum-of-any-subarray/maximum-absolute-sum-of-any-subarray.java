class Solution {
    public int maxAbsoluteSum(int[] nums) {
        int maxEnding = nums[0];
        int minEnding = nums[0];
        int maxsum = nums[0];
        int minsum = nums[0];
        for(int i = 1 ; i < nums.length ; i++){
            maxEnding = Math.max(maxEnding+nums[i],nums[i]);
            maxsum = Math.max(maxsum,maxEnding);
            minEnding = Math.min(minEnding + nums[i], nums[i]);
            minsum = Math.min(minsum, minEnding);
        }
        return Math.max(Math.abs(maxsum), Math.abs(minsum));
        
    }
}