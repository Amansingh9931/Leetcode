class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Set<Integer> s=new HashSet<>();

        for(int i:bulbs){
            if(!s.contains(i))s.add(i);
            else s.remove(i);
        } 
        
        List<Integer> ans=new ArrayList<>(s);
        
        Collections.sort(ans);
        return ans;
    }
}