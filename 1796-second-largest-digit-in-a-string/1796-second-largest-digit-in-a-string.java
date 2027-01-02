class Solution {
    public int secondHighest(String s) {
        PriorityQueue<Integer> pq=new PriorityQueue<>(Collections.reverseOrder());
        for(char c:s.toCharArray()){
            if(Character.isDigit(c)){
                if(!pq.contains(c-'0'))pq.add(c-'0');
            }
        }

        if(pq.size()<2)return -1;
        pq.poll();
        return pq.peek();


    }
}