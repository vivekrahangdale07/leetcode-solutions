class Solution {
    public int minimumAverageDifference(int[] arr) {
        int n = arr.length;
        if(n==1) return 0;
        long maxSum = 0;
        for(int i=0; i<n; i++) maxSum += arr[i];

        long secHalf = 0;
        int index = -1;
        long minDiff = Integer.MAX_VALUE;
        long currSum = 0;
        for(int i=0; i<n; i++){
            currSum += arr[i];
            long firstHalf = currSum / (long)(i+1);
            if(i<n-1) secHalf = (maxSum-currSum) / (long)(n-1-i);
            else secHalf = 0;
            long diff = Math.abs(firstHalf-secHalf);
            if(diff<minDiff){
                minDiff = diff;
                index = i;
            }
        }
        return index;
    }
}