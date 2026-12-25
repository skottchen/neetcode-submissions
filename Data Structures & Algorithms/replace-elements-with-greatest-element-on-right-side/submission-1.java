class Solution {
    public int[] replaceElements(int[] arr) {
        int greatestElemToRight = -1;

        for (int i = arr.length - 1; i >= 0; i--) {
            int temp = arr[i];
            arr[i] = greatestElemToRight;
            greatestElemToRight = Math.max(greatestElemToRight, temp);
        }

        return arr;
    }
}