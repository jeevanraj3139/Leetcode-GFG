class Solution {
    public int addDigits(int num) {
        int sum = 0;
        int temp = 0;
        if(String.valueOf(num).length() == 1){
            return num;
        }
        while(String.valueOf(num).length() != 1){
            while(num!=0){
                int digit = num%10;
                sum = sum + digit;
                num = num/10;
            }
            num = sum;
            temp = num;
            sum = 0;
        }
        return temp;
    }
}