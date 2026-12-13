class Solution {
    public int[] productExceptSelf(int[] nums) {
        
        int [] prefix = new int [nums.length];

        int factor = 1;

        for(int i = 0; i < nums.length; i++){

            prefix[i]= nums[i] * factor;
            factor = prefix[i];
        } 
        int [] sufix = new int [nums.length];
         factor = 1;

        for(int i = nums.length-1; i >=0; i--){
            sufix[i]= nums[i] * factor;
            factor = sufix[i];
        } 

        int [] ans = new int [nums.length];
        
        for(int i=0 ; i < nums.length; i++){
            if (i == 0 ){
                ans[i]= sufix[i+1];
            }
            else if (i == nums.length-1){
                ans[i] = prefix[i-1];
            }
            else{
                ans[i]= prefix[i-1]*sufix[i+1];
            }
        }
        return ans;



    }
}  
