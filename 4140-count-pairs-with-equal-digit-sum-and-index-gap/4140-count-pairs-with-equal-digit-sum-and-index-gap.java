class Solution {
    public long countPairs(int[] nums, int d) {
        int n = nums.length;
        int[] arr = new int[n];
        for(int i=0; i<n; i++){
            int digitSum = 0;
            int num = nums[i];
            while(num > 0){
                int digit = num%10;
                digitSum += digit;
                num /= 10;
            }
            arr[i] = digitSum;
        }

        HashMap<Integer, Integer> map = new HashMap<>();
        long cnt = 0;

        for (int j = d; j < n; j++) {
            map.put(arr[j - d], map.getOrDefault(arr[j - d], 0) + 1);
            cnt += map.getOrDefault(arr[j], 0);
        }

        return cnt;
    }
}