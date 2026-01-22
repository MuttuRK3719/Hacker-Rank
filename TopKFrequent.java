Example 1:

Input: nums = [1,1,1,2,2,3], k = 2

Output: [1,2]

Example 2:

Input: nums = [1], k = 1

Output: [1]

Example 3:

Input: nums = [1,2,1,2,1,2,3,1,3,2], k = 2

Output: [1,2]

public int[] topKFrequent(int[] nums, int k) {
        int[]res=new int[k];
        Map<Integer,Integer> fre=new HashMap<>();
        for(int ele:nums){
            fre.put(ele,fre.getOrDefault(ele,0)+1);
        }
        PriorityQueue<Integer> que=new PriorityQueue<>((a,b)->fre.get(a)-fre.get(b));
        for(Map.Entry<Integer,Integer> entry:fre.entrySet()){
            int key=entry.getKey();
            que.offer(key);
            if(que.size()>k)que.poll();
        }
        for(int i=0;i<k;i++){
            res[i]=que.poll();
        }
        return res;
    }
