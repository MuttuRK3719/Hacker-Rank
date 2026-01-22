Input: nums1 = [1,7,11], nums2 = [2,4,6], k = 3
Output: [[1,2],[1,4],[1,6]]
Explanation: The first 3 pairs are returned from the sequence: [1,2],[1,4],[1,6],[7,2],[7,4],[11,2],[7,6],[11,4],[11,6]
class Solution {
    public List<List<Integer>> kSmallestPairs(int[] nums1, int[] nums2, int k) {
        PriorityQueue<int[]> que=new PriorityQueue<>((a,b)->a[0]+a[1]-b[0]-b[1]);
        for(int i=0;i<Math.min(nums1.length,k);i++){
            que.offer(new int[]{nums1[i],nums2[0],0});
        }
        List<List<Integer>> res=new ArrayList<>();
        while(k-->0){
            int[] curr=que.poll();
            res.add(Arrays.asList(curr[0],curr[1]));
            if(curr[2]+1<nums2.length){// curr[2]+1 means index of nums2
                curr[1]=nums2[curr[2]+1];// means updating the with current value
                curr[2]++;//updating the index
                que.offer(curr);
            }
        }
        return res;
    }
}
