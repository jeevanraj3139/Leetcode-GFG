class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        Set<Integer> l1 = new HashSet<>();
        List<Integer> l2 = new ArrayList<>();
        for(int i=0;i<nums2.length;i++){
            l2.add(nums2[i]);
        }
        for(int j =0;j<nums1.length;j++){
            if(l2.contains(nums1[j])){
                l1.add(nums1[j]);
            }
        }
        int[] arr = new int[l1.size()];
        int k =0;
        for(int f:l1){
            arr[k++] = f;
        }
        return arr;
    }
}