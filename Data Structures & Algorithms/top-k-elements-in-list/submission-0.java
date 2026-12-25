class Solution {
    public int[] topKFrequent(int[] nums, int k) {
                HashMap<Integer, Integer> map = new HashMap<>();

        // store the values in the hashmap
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }
        // store the values in the list so we can sort
        List<Map.Entry<Integer, Integer>> list = new ArrayList<>(map.entrySet());

        // lets sort the list only
        list.sort((a, b) -> Integer.compare(b.getValue(), a.getValue()));

        int[] result = new int[k];

        for (int i = 0; i < k; i++) {
            result[i] = list.get(i).getKey();
        }

        return result;
    }
}
