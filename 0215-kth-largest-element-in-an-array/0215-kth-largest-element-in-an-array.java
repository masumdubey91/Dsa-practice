import java.util.Arrays;

class Solution {
    public int findKthLargest(int[] nums, int k) {
PriorityQueue<Integer> pq=new PriorityQueue<>();
for(int num:nums){
    if(pq.size()<k){
        pq.add(num);
    }
    else if(num>pq.peek()){
        pq.poll();
        pq.add(num);

    }
}
return pq.peek();
    }

}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna