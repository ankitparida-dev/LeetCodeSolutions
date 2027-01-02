class Solution {
    public int secondHighest(String s) {
        int largest=-1;
        int slargest=-1;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch>='0' && ch<='9'){
                int num=ch-'0';
                if(num>largest){
                    slargest=largest;
                    largest=num;
                }
                else if(num>slargest && num<largest){
                    slargest=num;
                }
            }
        }
        return slargest;
    }
}