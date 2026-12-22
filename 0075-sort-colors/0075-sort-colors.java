class Solution {
    public void sortColors(int[] nums) {
        int count_zero = 0;
        int count_one = 0;
        int count_two = 0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==0){
                count_zero++;
            }else if(nums[i]==1){
                count_one++;
            }else{
                count_two++;
            }
        }
        int ind = 0;
        for(int i=0;i<count_zero;i++){
            nums[ind] = 0;
            ind++;
        }
        for(int i=0;i<count_one;i++){
            nums[ind] = 1;
            ind++;
        }
        for(int i=0;i<count_two;i++){
            nums[ind] = 2;
            ind++;
        }
    }
}