class Solution {
    public boolean lemonadeChange(int[] bills) {
        int change=0;
        int numbs5=0;
        int numbs10=0;
        for(int i=0;i<bills.length;i++){
            if(bills[i]==5){
                numbs5++;
            }
            else if(bills[i]==10){
                   if(numbs5>0){
                    numbs10++;
                    numbs5--;
                   }else{
                    return false;
                   }
                }
           else if(bills[i]==20){
            if(numbs10>0 && numbs5>0){
                numbs10--;
                numbs5--;
            }
            else if(numbs5>=3){
                numbs5-=3;
            }
            else{
                return false;
            }
           }      
        }
        return true;
    }
}