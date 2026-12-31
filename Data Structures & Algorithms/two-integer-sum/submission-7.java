class Solution {
    public int[] twoSum(int[] nums, int target) {
        // int[] result = bruteForceApproach(nums, target);

        int[] result = optimzedApproach(nums, target);

        return result;
    }

    private int[] optimzedApproach(int[] nums, int target) {

        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i < nums.length; i++) {
            int compliment = target - nums[i];

            if(map.containsKey(compliment)) {
                return new int[]{map.get(compliment), i};
            } else {
                map.put(nums[i], i);
            }            
        }
        return new int[]{-1, -1};

        
    }

    private int[] bruteForceApproach(int[] nums, int target) {

        for(int i = 0; i < nums.length; i++) {
            for(int j = i + 1; j < nums.length; j++) {
                if(nums[i] + nums[j] == target)
                    return new int[]{i, j};
            }
        }
        return new int[]{-1, -1};
    }
}
