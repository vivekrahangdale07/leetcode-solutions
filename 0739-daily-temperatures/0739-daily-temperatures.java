
class Pair implements Comparable<Pair> {
    int indx;
    int ele;

    Pair(int indx, int ele) {
        this.indx = indx;
        this.ele = ele;
    }

    public int compareTo(Pair p) {
        return this.indx - p.indx;
    }
}

class Solution {
    public int[] dailyTemperatures(int[] arr) {
        Stack<Pair> st = new Stack<>();

        int n = arr.length;
        int[] ans = new int[n];

        for (int i = n - 1; i >= 0; i--) {
            // Remove temperatures smaller than or equal to current
            while (!st.isEmpty() && st.peek().ele <= arr[i])  st.pop();
            // Find next  day with high temp index
            if (!st.isEmpty()) ans[i] = st.peek().indx - i;
             else ans[i] = 0;
        
            st.push(new Pair(i, arr[i]));
        }
        return ans;
    }
}
