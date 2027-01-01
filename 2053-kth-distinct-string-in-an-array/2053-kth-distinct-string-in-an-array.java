class Solution {
    public String kthDistinct(String[] arr, int k) {
        Set<String> st1 = new LinkedHashSet<>();
        Set<String> st2 = new LinkedHashSet<>();
        for(String str : arr){
            if(st1.contains(str)){
                st1.remove(str);
            }
            if(!st1.contains(str) && !st2.contains(str)){
                st1.add(str);
                st2.add(str);
            }
        }
        if(st1.size()<k){
            return "";
        }
        for(String str : st1){
            k--;
            if(k==0){return str;}
        }
        return "";
        
    }
}