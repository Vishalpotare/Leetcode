class Solution {
    public int accountBalanceAfterPurchase(int purchaseAmount) {
        int amount=100;
        if(purchaseAmount<5){
            return amount-0;
        }
        else if(purchaseAmount<15){
            return amount-10;
        }
        else if(purchaseAmount<25){
             return amount-20;
        }
          else if(purchaseAmount<35){
              return amount-30;
        }
          else if(purchaseAmount<45){
             return amount-40;
        }
          else if(purchaseAmount<55){
              return amount-50;
        }
          else if(purchaseAmount<65){
             return amount-60;
        }
          else if(purchaseAmount<75){
              return amount-70;
        }
          else if(purchaseAmount<85){
             return amount-80;
        }
          else if(purchaseAmount<95){
              return amount-90;
        }
          else{
            return amount-100;
          }
    }
}