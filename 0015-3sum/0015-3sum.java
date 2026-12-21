class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> res = new ArrayList<>();
       
        for(int i=0;i<nums.length-2;i++){
            if(i>0 && nums[i]==nums[i-1]){
                continue;
            }
            int k = i+1,j=nums.length-1;
            int sum = -1 * nums[i];
            while(k<j){
                 List<Integer> temp = new ArrayList<>();
                int s = nums[k]+nums[j];
                if(s == sum){
                    temp.add(nums[i]);
                    temp.add(nums[k]);
                    temp.add(nums[j]);
                    res.add(temp);
                    k++;
                    j--;
                    while(k<nums.length && nums[k]==nums[k-1]){
                        k++;
                    }
                    while(j>=0 && nums[j]==nums[j+1]){
                        j--;
                    }
                }else if(s<sum){
                    k++;
                }else{
                    j--;
                }
            }
        }
        return res;
    }
}