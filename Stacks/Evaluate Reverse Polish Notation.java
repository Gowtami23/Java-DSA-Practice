class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> stack = new Stack<>();
        for(int i=0; i<tokens.length; i++){
            String ch = tokens[i];
            if(!ch.equals("+") && !ch.equals("-") &&
               !ch.equals("*") && !ch.equals("/")) {
                stack.push(Integer.parseInt(ch));

                 } else {
                int operand2 = stack.pop();
                int operand1 = stack.pop();
                 switch (ch) {
                    case "+":
                        stack.push(operand1 + operand2);
                        break;
                    case "-":
                        stack.push(operand1 - operand2);
                        break;
                    case "*":
                        stack.push(operand1 * operand2);
                        break;
                    case "/":
                        stack.push(operand1 / operand2);
                        break;
                }
                 }
        }

        return stack.pop();
    }
}
