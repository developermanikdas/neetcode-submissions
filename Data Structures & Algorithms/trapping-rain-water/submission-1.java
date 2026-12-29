class Solution {
    public int trap(int[] height) {
                int n = height.length;
        int total_water = 0;

        int[] left_heights = new int[n];
        int[] right_heights = new int[n];

        left_heights[0] = 0;
        right_heights[n - 1] = 0;

        // 0, 2, 0, 3, 1, 0, 1, 3, 2, 1

        int left_max = 0;
        for (int i = 1; i < n; i++) {
            left_max = Math.max(left_max, height[i - 1]);
            left_heights[i] = left_max;
        }

        int right_max = 0;
        for (int i = n - 2; i >= 0; i--) {
            right_max = Math.max(right_max, height[i + 1]);
            right_heights[i] = right_max;
        }

        for (int i = 0; i < n; i++) {

            int water = Math.min(left_heights[i], right_heights[i]) - height[i];

            if (water > 0) {
                total_water += water;
            }
        }

        return total_water;
    }
}
