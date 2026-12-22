class Solution {
    public int minDeletion(String s, int k) {
        HashMap <Character,Integer> map=new HashMap<>();
        for(char c:s.toCharArray()){
            map.put(c,map.getOrDefault(c,0)+1);
        }
        if(map.size()<=k){
            return 0;
        }
        ArrayList <Integer> freq=new ArrayList<>(map.values());
        Collections.sort(freq);
        int count=0;
        int remove=map.size()-k;
        for(int i=0;i<remove;i++){
            count+=freq.get(i);
        }
        return count;
    }
}