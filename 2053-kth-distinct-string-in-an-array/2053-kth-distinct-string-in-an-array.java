class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String,Integer> m=new HashMap<>();
        for(String s:arr){
            m.put(s,m.getOrDefault(s,0)+1);
        } 
        int c=0;
        for(String s:arr){
            if(m.get(s)==1)c++;
            if(c==k)return s;
        }
        return "";
    }
}