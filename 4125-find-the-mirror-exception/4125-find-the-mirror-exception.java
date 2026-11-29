class Solution {
    public int findMirrorException(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for(int num : nums) {
            set.add(num);
        }
        for(int ele : set){
            int num = ele;
            int rev = 0;
            while(num > 0){
                int digit = num%10;
                rev = rev*10 + digit;
                num /= 10;
            }
            if(!set.contains(rev)) return ele;
        }
        return -1;
    }
}