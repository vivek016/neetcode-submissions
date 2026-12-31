class Solution {
    public int maxSubArray(int[] nums) {
        int cs = 0;
        int ms = 0;

        for(int i = 0; i < nums.length; i++) {
            cs = cs + nums[i];
            if(cs < 0) {
                cs = 0;
            }
           ms = Math.max(ms, cs);
        }
        if(ms == 0) {
            Arrays.sort(nums);
            return nums[nums.length - 1];
        }
        return ms;
        
    }

    /*
    int largest_sum = nums[0];
        int n = nums.length;
        for(int i = 0; i < n; i++) {
            for(int j = i; j < n; j++) {
                int current_sum = 0;
                for(int k = i; k <= j; k++) {
                    current_sum += nums[k];
                }
                largest_sum = Math.max(largest_sum, current_sum);
            }
        }
        return largest_sum;
    */
}
