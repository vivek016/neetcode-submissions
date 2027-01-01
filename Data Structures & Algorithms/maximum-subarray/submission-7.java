class Solution {
    public int maxSubArray(int[] nums) {

        int max = Integer.MIN_VALUE;
        int currentSum = 0;

        for (int i = 0; i < nums.length; i++) {

            if (currentSum + nums[i] > nums[i]) {
                currentSum = currentSum + nums[i];
            } else {
                currentSum = nums[i];
            }

            if (currentSum > max) {
                max = currentSum;
            }
        }

        return max;
    }
}