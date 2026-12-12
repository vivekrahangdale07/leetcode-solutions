// class Solution {
//     public long maxProduct(int[] nums) {
//         for(int i=0; i<nums.length; i++){
//             if(nums[i] < 0) nums[i] = -nums[i];
//         }
//         Arrays.sort(nums);
       
//         long ans =  (long)(nums[nums.length-1]* nums[nums.length-2]* 100000);
//         return ans;
//     }
// }

class Solution {
    // public long maxProduct(int[] nums) {
    //     for(int i=0; i<nums.length; i++){
    //         if(nums[i] < 0) nums[i] = -nums[i];
    //     }
    //     Arrays.sort(nums);
       
    //     long ans =  (long)nums[nums.length-1]* nums[nums.length-2]* 100000;
    //     return ans;
    // }
    public long maxProduct(int[] nums) {

        long max1 = 0;
        long max2 = 0;

        for(int num : nums) {
            long val = Math.abs((long) num);

            if(val >= max1) {
                max2 = max1;
                max1 = val;
            }
            else if(val > max2) {
                max2 = val;
            }
        }

        return max1 * max2 * 100000;
    }
}
