class Solution {
    public int maxArea(int[] heights) {
        int max_water = 0;
        int left = 0;
        int right = heights.length - 1;

        while (left < right) {
            int distance = right - left;
            int min_h = Math.min(heights[left], heights[right]);
            int water = distance * min_h;
            max_water = Math.max(max_water, water);

            if (heights[left] < heights[right]) {
                left++;
            } else {
                right--;
            }
        }

        return max_water;
    }
}
