class Solution {
    public int longestConsecutive(int[] nums) {
        if (nums.length == 0) {
            return 0;
        }

        Arrays.sort(nums);

        int bestLength = 1;

        int currStart = 0;
        int currentLength = 1;

        for (int i = 0; i < nums.length - 1; i++) {
            if (nums[i + 1] - nums[i] == 1) {
                currentLength++;
            } else if (nums[i + 1] - nums[i] == 0) {
                continue;
            } else {
                currStart = i + 1;
                currentLength = 1;
            }

            if (currentLength > bestLength) {
                bestLength = currentLength;
            }
        }
        return bestLength;
    }
}
