class Solution {
    public String[] assignUmbrella(int[] rain) {
        int n = rain.length;
        String[] ans = new String[n];
        int AliceCnt = 0;
        int BobCnt = 0;
        for (int i = 0; i < n; i++) {
            if (rain[i] == 0) ans[i] = "None";
            else if (i < n - 1 && rain[i + 1] == 1 && AliceCnt <= BobCnt) {
                ans[i] = "Alice";
                AliceCnt++;
            }
            else {
                ans[i] = "Bob";
                BobCnt++;
            }
        }

        return ans;
    }
}