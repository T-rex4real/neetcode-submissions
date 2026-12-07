class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> seen = new HashSet<>();

        for (int num : nums) {
            // HashSet.add() returns false if 'num' is already present
            if (!seen.add(num)) {
                return true;
            }
        }

        return false;
    }
}