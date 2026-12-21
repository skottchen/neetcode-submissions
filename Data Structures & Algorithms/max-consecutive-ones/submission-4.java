class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        // Time: O(n)
        // Space: O(1)

        int consecOnes = 0;
        int maxConsecOnes = 0;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 1) {
                consecOnes += 1;
                maxConsecOnes = Math.max(maxConsecOnes, consecOnes);
            } else {
                consecOnes = 0;
            }

        }
        return maxConsecOnes;
    }
}