class Solution {
    public int[] getConcatenation(int[] nums) {
        int [] newArr = new int[2 * nums.length];
        int j = 0;
        for (int i = 0; i < newArr.length; i++){
            
            if (i < nums.length){
                newArr[i] = nums[i];
            } else{
                newArr[i] = nums[j++];
            }
        }

        return newArr;
    }
}