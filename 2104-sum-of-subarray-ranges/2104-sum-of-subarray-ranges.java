class Solution {
    public long subArrayRanges(int[] nums) {
        long r=0;
          for (int i = 0; i < nums.length; i++) {
        int max=nums[i];

        int min=nums[i];

            for (int k = i; k <nums.length; k++) {

              
                    if(max<nums[k]){
                        max=nums[k];
                    }
                    if(min>nums[k]){
                        min=nums[k];
                    }
                    r+=max-min;

                
    }
}
                    return r;
          }
          }