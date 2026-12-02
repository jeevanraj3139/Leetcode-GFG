class Solution{
    public int maxArea(int[] height){
        int wid;
        int area;
        int hei;
        int i = 0;
        int j = height.length - 1;
        int maxarea = 0;
        while(i<j){
            hei = Math.min(height[i], height[j]);
            wid = j-i;
            area = hei*wid;
            maxarea = Math.max(area, maxarea);
            if(height[i]<height[j]){
                i++;
            }
            else{
                j--;
            }
        }
        return maxarea;    
    }
}