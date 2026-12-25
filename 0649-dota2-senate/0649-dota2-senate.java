class Solution {
    public String predictPartyVictory(String senate) {
        int n=senate.length();

        Queue<Integer> dire=new LinkedList<>();
        Queue<Integer> radient=new LinkedList<>();

        for(int i=0;i<n;i++){
            if(senate.charAt(i)=='D')dire.add(i);
            else radient.add(i);
        }

        while(!dire.isEmpty() && !radient.isEmpty()){
            int d=dire.poll();
            int r=radient.poll();
            if(d>r)radient.add(r+n);
            else dire.add(d+n);
        }
        return dire.isEmpty()?"Radiant":"Dire";
    }
}