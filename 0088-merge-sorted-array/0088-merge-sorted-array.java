class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int[] res = new int[m+n];
        int index = 0;
        for(int i=0;i<m;i++){
            res[index++]=nums1[i];
        }
        for(int j=0;j<n;j++){
            res[index++]=nums2[j];
        }
        Arrays.sort(res);
        for(int i=0;i<nums1.length;i++){
            nums1[i]=res[i];
        }
    }
}