class Solution {
    // static{
    //     Runtime.getRuntime().addShutdownHook(new Thread(()->{
    //         try(java.io.FileWriter f=new java.io.FileWriter("display_runtime.txt")){
    //             f.write("0");
    //         }catch(Exception e){

    //         }
    //     }));
    // };
    public String longestPalindrome(String s) {
        int n = s.length();
        int[][] dp = new int[n][n];
        int max = 1;
        for (int i = 0; i < n; i++) {
            int row = 0;
            for (int col = i; col < n; col++) {
                if (col == row) dp[row][col] = 1;
                else if (s.charAt(row) == s.charAt(col)) {
                    if (col == row + 1) dp[row][col] = 2;
                    else if (dp[row + 1][col - 1] != 0) dp[row][col] = dp[row + 1][col - 1] + 2;
                }
                max = Math.max(max, dp[row][col]);
                row++;
            }
        }
        String ans = "";
        for (int i = 0; i < n; i++) {
            int row = 0;
            for (int col = i; col < n; col++,row++) {
                if (dp[row][col] == max){
                    ans = s.substring(row,col+1);
                    return ans;
                }
            }
        }
        return ans;
    }
}