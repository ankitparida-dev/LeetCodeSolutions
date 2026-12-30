class Solution {
    public int[] freqCalc(String s){
        int freq[]=new int[26];
        char a[]=s.toCharArray();
        for(int i=0;i<a.length;i++){
            freq[a[i]-'a']++;
        }
        return freq;
    }
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()){
            return false;
        }
        
      int a[]=freqCalc(s);
      int b[]=freqCalc(t);
       return Arrays.equals(a,b);
    }
}