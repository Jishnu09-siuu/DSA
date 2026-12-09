class Solution {
    public int maximumSum(int[] arr) {
        int noDelete = arr[0];
        int oneDelete = Integer.MIN_VALUE; // Impossible to delete the only element at index 0
        int res = arr[0];

        for (int i = 1; i < arr.length; i++) {
            int prevNoDelete = noDelete;
            int prevOneDelete = oneDelete;

            // State 1: Standard Kadane's (0 deletions)
            noDelete = Math.max(prevNoDelete + arr[i], arr[i]);

            // State 2: Exactly 1 deletion
            // Choice A: Already deleted an earlier element, so we MUST include arr[i]
            int v2;
            if (prevOneDelete == Integer.MIN_VALUE) {
                v2 = arr[i]; // At i = 1, this means deleting arr[0] and keeping arr[1]
            } else {
                v2 = prevOneDelete + arr[i];
            }

            // Choice B: Delete arr[i] right now by carrying forward prevNoDelete
            oneDelete = Math.max(v2, prevNoDelete);

            // Update global maximum across both states
            res = Math.max(res, Math.max(noDelete, oneDelete));
        }

        return res;
    }
}