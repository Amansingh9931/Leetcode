class Solution {
    public int findCenter(int[][] edges) {
        Map<Integer,Integer> m=new HashMap<>();
        for(int[] i:edges){
            int u=i[0],v=i[1];
            m.put(u,m.getOrDefault(u,0)+1);
            m.put(v,m.getOrDefault(v,0)+1);
        }

        int target=edges.length;

        // for(Map.Entry<Integer,Integer> entry:m.entrySet()){
        //     if(entry.getValue()==target)return entry.getKey();
        // }

        for(int i:m.keySet()){
            if(m.get(i)==target)return i;
        }

        return -1;
    }
}