class Solution {
    public HashMap<Character,Integer> freqCalc(String s){
       char a[]=s.toCharArray();
       HashMap <Character,Integer> map=new HashMap<>();
       for(int i=0;i<a.length;i++){
        map.put(a[i],map.getOrDefault(a[i],0)+1);
       }
       return map;
    }
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()){
            return false;
        }
        
       HashMap <Character,Integer> map1=freqCalc(s);
       HashMap <Character,Integer> map2=freqCalc(t);
       return map1.equals(map2);
    }
}