class Solution {
    public String replaceDigits(String s) {
        StringBuilder st = new StringBuilder();
        st.append(s.charAt(0));
        for(int i=1; i<s.length(); i++){
            if(Character.isDigit(s.charAt(i))){
                int a = s.charAt(i) - '0';
                int b = (int)s.charAt(i-1);
                int add = a+b;
                char ch = (char)add;
                st.append(ch);
            }
            else st.append(s.charAt(i));
        }
        return st.toString();

    }
}