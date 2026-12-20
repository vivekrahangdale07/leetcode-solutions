class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        // if(n==1) return 0;
        long sum = 0;
        for(int low=0; low<n; low++){
            long max = Long.MIN_VALUE;
            long min = Long.MAX_VALUE;
            for(int high=low; high<n; high++){
                max = Math.max(nums[high],max);
                min = Math.min(nums[high],min);
                long diff = max - min;
                sum += diff;
            }
        }
        return sum;
    }
}