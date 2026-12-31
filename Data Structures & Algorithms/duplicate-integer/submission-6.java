class Solution {
    public boolean hasDuplicate(int[] nums) {
        
        // boolean result = bruteForceApp(nums);
        boolean result = optimzedApp(nums);

        return result;
    }
    private boolean optimzedApp(int[] nums) {
        Set<Integer> set = new HashSet<>();
        
        for(int i = 0; i < nums.length; i++) {
            set.add(nums[i]);
        }

        return set.size() != nums.length;
    

    }
    private boolean bruteForceApp(int[] nums) {
        for(int i = 0; i < nums.length; i++) {
            for(int j = i + 1; j < nums.length; j++) {
                if(nums[i] == nums[j])
                    return true;
            }
        }
        return false;
    }
}