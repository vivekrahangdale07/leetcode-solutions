class Solution {
    public String resultingString(String s) {
        int n = s.length();
        StringBuilder ans = new StringBuilder();
        if(n == 1) return s;
        Stack<Character> st  = new Stack<>();
        st.push(s.charAt(0));
        for(int i=1; i<n; i++){
            char ch = s.charAt(i);
            if(st.size()>0 && (Math.abs(st.peek() - ch) == 1 ||  Math.abs(st.peek() - ch) == 25)) st.pop();
            else st.push(ch);
        }
 
        while(st.size()>0){
            char top = st.pop();
            ans.append(top);
        }
        ans.reverse();
        return ans.toString();
    }
}