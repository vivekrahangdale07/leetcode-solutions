class Solution {
    // public String removeOuterParentheses(String s) {
    //     int n = s.length();
    //     StringBuilder str = new StringBuilder();
    //     Stack<Character> st = new Stack<>();
    //     for(int i=0; i<n; i++){
    //         char ch = s.charAt(i);
    //         if(ch == '(') st.push(ch);
    //         else {
    //             char ch1 = s.charAt(i);
    //             if(st.size()>0) {
    //                 char top = st.pop();
    //                 str.append(top);
    //             }
    //             str.append(ch1);
    //         }
    //     }

    //     while(st.size()>0) str.append(st.pop());
    //     return str.toString();
    // }

    public String removeOuterParentheses(String s) {
        Stack<Character> st = new Stack<>();
        StringBuilder str = new StringBuilder();

        for(int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if(ch == '(') {
                if(st.size() > 0) {
                    str.append(ch);
                }
                st.push(ch);
            }
            else {
                st.pop();
                if(st.size() > 0) str.append(ch);
            }
        }
        return str.toString();
    }
}