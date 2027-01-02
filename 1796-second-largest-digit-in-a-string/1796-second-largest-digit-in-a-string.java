class Solution {
    public int secondHighest(String s) {
        int n = s.length();
        HashSet<Integer>  set = new HashSet<>();
        for(int i=0; i<n; i++){
            char ch = s.charAt(i);
            if(Character.isDigit(ch)) set.add(ch-'0');
        }
        
        if(set.size() == 1 || set.size() == 0) return -1;
        int max = Integer.MIN_VALUE;
        for(int val : set){
            max = Math.max(max,val);
        }

        int secMax = Integer.MIN_VALUE;
        for(int val : set){
            if (val > secMax && val != max) secMax = val;
            
        }
        return secMax;
    }
}