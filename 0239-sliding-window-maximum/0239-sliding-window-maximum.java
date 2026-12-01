class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        Deque<Integer> dque = new ArrayDeque<>();
        int[] ans = new int[nums.length-k+1];
        int x = 0;;
        for(int i = 0;i<k;i++){
            if(dque.isEmpty()){
                dque.addLast(i);
            }
            else{
                while(!dque.isEmpty() && nums[dque.getLast()]<nums[i]){
                    dque.removeLast();
                }
                dque.addLast(i);
            }
        }
        for(int i = k;i<nums.length;i++){
            ans[x++]=nums[dque.getFirst()];

            while(!dque.isEmpty() && i-k==dque.getFirst()){
                dque.removeFirst();
            }
            while(!dque.isEmpty() && nums[dque.getLast()]<nums[i]){
                    dque.removeLast();
                }
            dque.addLast(i);
        }
        ans[x++]=nums[dque.getFirst()];
        return ans;
    }
}