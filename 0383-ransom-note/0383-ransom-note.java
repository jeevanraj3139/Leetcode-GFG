class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        ArrayList <Character> a = new ArrayList<>();
        for(int i =0;i<magazine.length();i++){
            a.add(magazine.charAt(i));
        } 
        for(int j =0; j<ransomNote.length();j++){
            if(a.contains(ransomNote.charAt(j))){
                a.remove(Character.valueOf(ransomNote.charAt(j)));
            }
            else{
                return false;
            }
        }
        return true;
    }
}