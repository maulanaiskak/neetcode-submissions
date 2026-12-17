class Solution {
    public int[] twoSum(int[] nums, int target) {
        var complements = new HashMap<Integer, Integer>();

        for (var i = 0; i < nums.length; i++) {
            var complement = target - nums[i];

            if (complements.containsKey(complement)) {
                return new int[] {complements.get(complement), i};
            }

            complements.put(nums[i], i);
        }

        return new int[0];
    }
}
