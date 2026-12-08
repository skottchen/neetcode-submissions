class Solution {
    public int[] getConcatenation(int[] nums) {
        // Time: O(n)
        // Space: O(n)

        int [] newArr = new int[2 * nums.length];
        int j = 0;
        for (int i = 0; i < nums.length; i++){
            newArr[i] = nums[i];
        }

        for (int i = nums.length; i < newArr.length; i++){
            newArr[i] = nums[j++];
        }

        return newArr;

    }
}