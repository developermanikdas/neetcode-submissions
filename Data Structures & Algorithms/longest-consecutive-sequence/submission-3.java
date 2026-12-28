class Solution {
    public int longestConsecutive(int[] nums) {
        if(nums.length == 0){
            return 0; 
        }

        Arrays.sort(nums);
        int bestLen = 1;
        int curLen = 1;

        for (int i = 0; i < nums.length - 1; i++) {
            if (nums[i + 1] - nums[i] == 1) {
                curLen++;
            } else if (nums[i + 1] - nums[i] == 0) {
                continue;
            } else {
                curLen = 1;
            }

            bestLen = Math.max(curLen, bestLen);
        }

        return bestLen;
    }
}
