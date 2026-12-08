class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        if (n <= 1) {
            return 0;
        }

        long totalSum = 0;
        for (int num : nums) {
            totalSum += num;
        }

        long minDiff = Long.MAX_VALUE;
        int minIndex = 0;
        long prefixSum = 0;

        for (int i = 0; i < n; i++) {
            prefixSum += nums[i];

            long leftAvg = prefixSum / (i + 1);
            // Avoid division by zero on the last element
            long rightAvg = (i == n - 1) ? 0 : (totalSum - prefixSum) / (n - i - 1);

            long diff = Math.abs(leftAvg - rightAvg);

            if (diff < minDiff) {
                minDiff = diff;
                minIndex = i;
            }
        }

        return minIndex;
    }
}
