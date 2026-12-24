class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(nums);
        for(int i=0;i<nums.length-3;i++){
            if(i>0 && nums[i]==nums[i-1]){
                continue;
            }
            for(int k=i+1;k<nums.length-2;k++){
                if(k>i+1 && nums[k]==nums[k-1]){
                    continue;
                }
                int j = k+1;
                int l = nums.length-1;

                while(j<l){
                    
                    long s =(long) nums[i]+nums[k]+nums[j]+nums[l];
                    if(s==target){
                        List<Integer> temp = new ArrayList<>();
                        temp.add(nums[i]);
                        temp.add(nums[k]);
                        temp.add(nums[j]);
                        temp.add(nums[l]);
                        res.add(temp);
                        j++;
                        l--;
                        
                        while(j<nums.length && nums[j]==nums[j-1] && j<l){
                        j++;
                    }
                    while(l>=0 && nums[l]==nums[l+1] && l>j){
                        l--;
                    }
                    }else if(s<target){
                        j++;
                    }else{
                        l--;
                    }
                    
                }
            }
        }
        return res;
    }
}