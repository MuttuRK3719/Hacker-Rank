Input:
["KthLargest", "add", "add", "add", "add", "add"]
[[3, [4, 5, 8, 2]], [3], [5], [10], [9], [4]]

Output: [null, 4, 5, 5, 8, 8]

class KthLargest {
    int k;
    PriorityQueue<Integer> que=new PriorityQueue<>();
    public KthLargest(int k, int[] nums) {
       this.k=k;
        for(int ele:nums){
        add(ele);
        }
    }
    
    public int add(int val) {
        que.offer(val);
        if(que.size()>k)que.poll();
        return que.peek();
    }
}
