class Solution {
    public boolean hasDuplicate(int[] nums) {
        var numList = new ArrayList<Integer>();

        for (var num : nums) {
            if (numList.contains(num)) {
                return true;
            }

            numList.add(num);
        }

        return false;
    }
}