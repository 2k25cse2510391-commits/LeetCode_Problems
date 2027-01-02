class Solution {
    public int secondHighest(String s) {
        int max = 0;
        int secmax = -1;
        for(int a = 0 ; a<s.length();a++){
            if(s.charAt(a)>='0' && s.charAt(a)<='9'){
                max=Math.max(max,s.charAt(a)-'0');
            }
        }
        for(int a = 0;a<s.length();a++){
            if(s.charAt(a)>='0' && s.charAt(a)<='9'){
                int temp = s.charAt(a)-'0';
                if(temp>secmax && temp<max){
                    secmax=temp;
                }
            }
        }
        return secmax;

    }
}