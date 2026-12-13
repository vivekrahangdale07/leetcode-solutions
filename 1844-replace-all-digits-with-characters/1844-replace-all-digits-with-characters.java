class Solution {
    public String replaceDigits(String s) {
        StringBuilder st = new StringBuilder();
        // add first character
        st.append(s.charAt(0));
        for(int i=1; i<s.length(); i++){
            if(Character.isDigit(s.charAt(i))){
                // cnvrt curr char into int 
                int a = s.charAt(i) - '0';
                // cnvrt pre char into int
                int b = (int)s.charAt(i-1);
                // then add for eg 97 + 1 = 98 = b(ascii)
                int add = a+b;
                // cnvrt int to char
                char ch = (char)add;
                // add into ans
                st.append(ch);
            }
            else st.append(s.charAt(i));
        }
        return st.toString();

    }
}