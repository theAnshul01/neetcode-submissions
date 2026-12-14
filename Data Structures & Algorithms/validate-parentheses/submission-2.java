class Solution {
    public boolean isValid(String s) {
        char[] sArray = s.toCharArray();
        Stack<Character> st = new Stack<>();
        for(char c: sArray){
           if(c == '(' || c == '[' || c == '{'){
            st.push(c);
           }else {
                if(!st.isEmpty()){
                    if(c == ')' && st.peek() == '('){
                    st.pop();
                    } else if(c == ']' && st.peek() == '['){
                        st.pop();
                    } else if(c == '}' && st.peek() == '{'){
                        st.pop();
                    } else {
                        st.push(c);
                    }
                }
                else {
                    st.push(c);
                }
           }
            
        }

        return st.size() == 0;
    }
}
