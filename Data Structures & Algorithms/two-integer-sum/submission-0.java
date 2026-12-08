class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> m = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            m.put(nums[i], i);
        }

        for (int i = 0; i < nums.length; i++) {
            int searched = target - nums[i];
            if(m.containsKey(searched) && i != m.get(searched))
                return new int[]{i, m.get(searched)};
        }

        return new int[0];
    }
}
