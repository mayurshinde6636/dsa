class Solution {
    public int maxAbsoluteSum(int[] arr) {

        int maxEnd = 0, maxSum = Integer.MIN_VALUE;
        int minEnd = 0, minSum = Integer.MAX_VALUE;

        for(int i : arr)
        {
            maxEnd = Math.max(i, maxEnd + i);
            minEnd = Math.min(i, minEnd + i);

            maxSum = Math.max(maxSum, maxEnd);
            minSum = Math.min(minSum, minEnd);
        }

        return Math.max(maxSum, Math.abs(minSum));
    }
}