class Solution {
    public int calPoints(String[] operations) {
        // Time: O(n)
        // Space: O(n)

        ArrayList<Integer> stack = new ArrayList<>();
        for (int i = 0; i < operations.length; i++) {
            String str = operations[i];
            try {
                int num = Integer.parseInt(str);
                stack.add(num);
            } catch (NumberFormatException e) {
                if (str.equals("C")){
                    stack.remove(stack.size() - 1);

                } else if (str.equals("D")) {
                    int topElem = stack.get(stack.size() - 1);
                    stack.add(topElem * 2);

                } else { //i.equals("+") 
                    int topElem = stack.get(stack.size() - 1);
                    int elemBeforeTopElem = stack.get(stack.size() - 2);
                    stack.add(topElem + elemBeforeTopElem);
                }
            }
        }

        int result = 0;
        for (int nums: stack){
            result += nums;
        }
        return result;  
    }
}   