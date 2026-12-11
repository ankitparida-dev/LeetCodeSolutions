class Solution {
    public String frequencySort(String s) {
        HashMap <Character,Integer> map=new HashMap<>();
        for(Character c:s.toCharArray()){
            map.put(c,map.getOrDefault(c,0)+1);
        }
        PriorityQueue <Character> pq=new PriorityQueue <>((a,b)->map.get(b)-map.get(a));
        for(char ch:map.keySet()){
            pq.offer(ch);
        }
        StringBuilder sb=new StringBuilder();
        while(!pq.isEmpty()){
            char ch=pq.poll();
            for(int i=0;i<map.get(ch);i++){
                sb.append(ch);
            }
        }
        return sb.toString();
    }
}