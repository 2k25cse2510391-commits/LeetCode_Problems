class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        PriorityQueue<List<Integer>> maxHeap = new PriorityQueue<>((a,b) ->{
           return Integer.compare(b.get(0),a.get(0));
        });
        int[] ans = new int[nums.length-k+1];
        int x = 0;
        int i = 0;
        
        for(int j = 0;j<nums.length;j++){
            maxHeap.offer(List.of(nums[j],j));
            
            if(j-i+1>k){
                i++;
                while(maxHeap.peek().get(1)<i){
                    maxHeap.poll();
                }
            }
            if(j-i+1==k){
                ans[x++]=maxHeap.peek().get(0);
            }

        }
        return ans;
    }
}