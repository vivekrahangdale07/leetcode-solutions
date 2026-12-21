class Solution {
    public int clumsy(int n) {
        Stack<Integer> st = new Stack<>();
        st.push(n);

        int i = 0;

        for (int num = n - 1; num >= 1; num--) {
            int top = st.pop();

            switch (i % 4) {
                case 0:
                    st.push(top * num);
                    break;

                case 1:
                    st.push(top / num);
                    break;

                case 2:
                    st.push(top);
                    st.push(num);
                    break;

                case 3:
                    st.push(top);
                    st.push(-num);
                    break;
            }
            i++;
        }

        int ans = 0;
        while (!st.isEmpty()) {
            ans += st.pop();
        }

        return ans;
    }
}