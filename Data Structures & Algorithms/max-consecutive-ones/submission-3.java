class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int maxConsecOnes = 0;
        int consecOnes = 0;
        for (int i = 0; i < nums.length; i ++){
            if (nums[i] == 1) {
                consecOnes += 1;
            } else {
                maxConsecOnes = Math.max(maxConsecOnes, consecOnes);
                consecOnes = 0;
            }
        }
        maxConsecOnes = Math.max(maxConsecOnes, consecOnes);
        return maxConsecOnes;
    }
}