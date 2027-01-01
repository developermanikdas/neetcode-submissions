class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int max = piles[0];

        for (int i = 1; i < piles.length; i++) {
            max = Math.max(max, piles[i]);
        }

        int left = 1;
        int right = max;

        while (left < right) {
            int mid = left + (right - left) / 2;

            long current_total_time = 0;

            for (int j = 0; j < piles.length; j++) {
                int hours = piles[j] / mid;

                if (piles[j] % mid != 0) {
                    hours++;
                }

                current_total_time += hours;
            }

            if (current_total_time <= h) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }

        return left;
    }
}
