class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        ArrayList<Boolean> l = new ArrayList<>();
        int max = candies[0];
        for(int x : candies) max = Math.max(max, x);
        for(int i = 0; i < candies.length; i++){
            if(candies[i] + extraCandies >= max) l.add(true);
            else l.add(false);
        }
        return l;
    }
}