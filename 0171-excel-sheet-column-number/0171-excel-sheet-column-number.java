class Solution {
    public int titleToNumber(String columnTitle) {
        int result = 0;
        for(int i =0; i<columnTitle.length(); i++){
            char currentchar = columnTitle.charAt(i);
            int charvalue = currentchar - 'A' + 1;
            result = result * 26 + charvalue;
        }
        return result;
    }
}