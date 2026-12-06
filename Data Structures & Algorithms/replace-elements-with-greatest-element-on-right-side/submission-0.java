class Solution {
    public int[] replaceElements(int[] arr) {
        if (arr.length == 1) {
            return new int[]{-1};
        }

        int [] res = new int[arr.length];
        int maxRightElem = 0;
        for (int i = arr.length - 2; i >= 0; i--){
            maxRightElem = Math.max(maxRightElem, arr[i + 1]);
            if (i == arr.length - 1) {
                res[i] = -1;
            } else {
                res[i] = maxRightElem;
            }
        }
        res[arr.length - 1] = -1;
        return res;
    }
}