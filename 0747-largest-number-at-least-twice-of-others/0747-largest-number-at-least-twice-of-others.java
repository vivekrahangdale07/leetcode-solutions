class Solution {
    public int dominantIndex(int[] nums) {
        int n = nums.length;
        int max = Integer.MIN_VALUE;
        int index = -1;
        for(int i=0; i<n; i++){
            if(max<nums[i]){
                max = nums[i];
                index = i;
            }
        }
        int cnt = 0;
        for(int i=0; i<n; i++){
            if(nums[i] == max) continue;
            if(nums[i]*2 <= max) cnt++; 
        }
        if(cnt == n-1) return index;
        return -1;
    }
}