class Solution {
    public boolean isValid(String s) {
        // '(' -> false
        // ')(' -> false
        // '()' -> true
        // '([]{})' -> true

        // Store open brackets in Stack (openClose)
        // Store corresponding open close pairs in HashMap (bracketPairs)
        // Iterate through string using toCharArray
            // Place open brackets in openClose
            // If there is nothing in openClose to pop or close bracket does not match   corresponding open bracket on top of stack, return false
        // Check that the stack is empty

        Stack<Character> openClose = new Stack<>();
        Map<Character, Character> bracketPairs = new HashMap<>();
        bracketPairs.put('(', ')');
        bracketPairs.put('{', '}');
        bracketPairs.put('[', ']');

        for (char c: s.toCharArray()){
            if (bracketPairs.containsKey(c)) {
                openClose.push(c);
            } else {
                
                // openClose.isEmpty() here means the string started with closing bracket
                if (openClose.isEmpty() || c != bracketPairs.get(openClose.peek())){
                    return false;
                }

                openClose.pop();
            }
        }

        // System.out.println(openClose);
        return openClose.isEmpty();
    }
}
