class Solution {
    public int evalRPN(String[] tokens) {
    Stack<Integer> a = new Stack<>();

    for (int i=0; i<tokens.length; i++) {
        if (tokens[i].equals("+")) {
            a.push(a.pop() + a.pop());
        } else if (tokens[i].equals("-")) {
            int x = a.pop();
            int y = a.pop();
            a.push(y-x);
        } else if (tokens[i].equals("*")) {
            a.push(a.pop() * a.pop());
        } else if (tokens[i].equals("/")) {
            int x = a.pop();
            int y = a.pop();
            a.push(y/x);
        } else {
            a.push(Integer.parseInt(tokens[i]));
        }
    }
   
   return a.pop();
    }
}
