class Solution {

    // nums = [3,2,2,3], [2,2,_,_]

    // nums = [0,1,2,2,3,0,4,2], [0,1,3,0,4,_,_,_] 

    public int removeElement(int[] nums, int val) {

        int k = 0;
        
        for (int i = 0; i < nums.length; i++) {
            
            if (nums[i] != val) {
                nums[k++] = nums[i];
            }
        }

        return k;
    }
}