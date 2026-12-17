class Solution {
    public String removeKdigits(String num, int k) {
        if(k==0) return num;
        int n = num.length();
        Stack<Integer> st = new Stack<>();
        for(int i=0; i<n; i++){
            int ch = num.charAt(i)-'0';
            while(st.size() >0 && k>0  && st.peek() > ch ){
                st.pop();
                k--;
            }
            st.push(ch);
        }
        while(k > 0 && !st.isEmpty()) {
            st.pop();
            k--;
        }
       StringBuilder str = new StringBuilder();

        while(!st.isEmpty()) {
            str.append(st.pop());
        }

        str.reverse();

        int i = 0;

        while(i < str.length() && str.charAt(i) == '0') {
            i++;
        }

        String ans = str.substring(i);

        return ans.isEmpty() ? "0" : ans;
    }
}