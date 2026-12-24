class Solution {
    public int findDuplicate(int[] nums) {
        Arrays.sort(nums);
        int i=0;
        int no=0;
        int j = nums.length-1;
        while(i<=j){
            if(nums[i]==nums[i+1]){
                return no = nums[i];
            }
            else{
                i++;
                // j--;
            }
        }
        return no;
    }
}