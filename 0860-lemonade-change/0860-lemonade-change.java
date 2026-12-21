class Solution {
    public boolean lemonadeChange(int[] bills) {
        int five=0;
        int tens=0;
        for(int i=0;i<bills.length;i++){
            if(bills[i]==5){
                five++;
            }
            else if(bills[i]==10){
                if(five==0){
                    return false;
                }
                five--;
                tens++;
            }
            else if(bills[i]==20){
                if(five>0 && tens>0){
                    five--;
                    tens--;
                }
                else if(five>=3){
                    five-=3;
                }
                else{
                    return false;
                }
            }
        }
        return true;
    }
}