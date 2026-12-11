class Solution {
    public int mostFrequentEven(int[] nums) {
        HashMap <Integer,Integer> map=new HashMap<>();
        for(int num:nums){
            map.put(num,map.getOrDefault(num,0)+1);
        }
        int maxfreq=0;
        int ele=-1;
        for(int num:map.keySet()){
            int freq=map.get(num);
            if(num%2==0 && freq>maxfreq){
                maxfreq=freq;
                ele=num;
            }
            else if((num%2==0) && (freq==maxfreq) && (num<ele)){
                ele=num;
            }
        }
        return ele;
    }
}