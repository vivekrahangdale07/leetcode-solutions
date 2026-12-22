class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        for (int i = 0; i < s.length(); i++) freq[s.charAt(i) - 'a']++;
        Arrays.sort(freq);
        int unique = 0;
        for(int i=0; i<freq.length; i++){
            if(freq[i] > 0) unique++;
        }
        int d = unique-k;
        if(d<=0) return 0;
         int deletions = 0;

        for (int i = 0; i < 26 && d > 0; i++) {
            if (freq[i] > 0) {
                deletions += freq[i];
                d--;
            }
        }
        return deletions;
    }
}