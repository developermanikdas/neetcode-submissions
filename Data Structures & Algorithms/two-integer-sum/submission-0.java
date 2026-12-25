class Solution {
    public int[] twoSum(int[] nums, int target) {
        for (int i = 0; i < nums.length - 1; i++) {
            int current = nums[i];
            int need = target - current;
            for (int j = i + 1; j < nums.length; j++) {
                if (need == nums[j]) {
                    return new int[] { i, j };
                }
            }
        }

        return new int[] { -1, -1 };
    }
}
