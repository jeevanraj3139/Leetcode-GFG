class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,List<String>>store = new HashMap<>();
        for(String s:strs){
            char[] c = s.toCharArray();
            Arrays.sort(c);
            String st = new String(c);
            if(!store.containsKey(st)){
                store.put(st,new ArrayList<>());
                store.get(st).add(s);
            }
            else{
                store.get(st).add(s);
            }
        }
        return new ArrayList<>(store.values());
    }
}