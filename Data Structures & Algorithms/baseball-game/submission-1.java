class Solution {
    public int calPoints(String[] operations) {
        
        // Time: O(n)
        // Space: O(n)

        Stack<Integer> stack = new Stack<>();
        for (int i = 0; i < operations.length; i++) {
            String str = operations[i];
            try {
                int num = Integer.parseInt(str);
                stack.push(num);
            } catch (NumberFormatException e) {
                if (str.equals("C")){
                    stack.pop();

                } else if (str.equals("D")) {
                    int topElem = stack.peek();
                    stack.push(topElem * 2);

                } else { //i.equals("+") 
                    int topElem = stack.get(stack.size() - 1);
                    int elemBeforeTopElem = stack.get(stack.size() - 2);
                    stack.push(topElem + elemBeforeTopElem);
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