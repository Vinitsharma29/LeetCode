class Solution {
    public int maxArea(int[] height) {
        int right = height.length-1;
        int left=0;
        int max_area = 0;
        while(left<right){
            int width = Math.abs(left-right);
            int heigth1 = Math.min(height[left],height[right]);
            int area = width * heigth1;
            if(area>max_area){
                max_area = area;
            }
            if(heigth1 == height[left]){
                left++;
            }else{
                right--;
            }
        }
        return max_area;
    }
}