class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int n = bulbs.size();
        List<Integer> ans = new ArrayList<>();
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0; i<n; i++){
            map.put(bulbs.get(i),map.getOrDefault(bulbs.get(i),0)+1);
        }
        for(int key : map.keySet()){
            int freq = map.get(key);
            if(freq % 2 == 1) {
                ans.add(key);
            }
        }
        Collections.sort(ans);
        return ans;
    }
}