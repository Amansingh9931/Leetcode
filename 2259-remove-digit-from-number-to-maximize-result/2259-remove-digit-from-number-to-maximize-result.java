class Solution {
    public String removeDigit(String number, char digit) {
        int n=number.length();
        for(int i=1;i<n;i++){
            if(number.charAt(i-1)==digit){
                if(number.charAt(i)>number.charAt(i-1)){
                    return number.substring(0,i-1)+number.substring(i);
                }
            }
        }
        int lastIdx=number.lastIndexOf(digit);
        return number.substring(0,lastIdx)+number.substring(lastIdx+1);

    }
}