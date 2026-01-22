for this take (0,0) as region

Input: points = [[3,3],[5,-1],[-2,4]], k = 2
Output: [[3,3],[-2,4]]

class Solution {
    public int[][] kClosest(int[][] points, int k) {
    PriorityQueue<double[]>que=new PriorityQueue<>
            ((a,b)->Double.compare(Math.sqrt(Math.pow(b[0],2)+Math.pow(b[1],2))
                                ,Math.sqrt(Math.pow(a[0],2)+Math.pow(a[1],2))));
        for(int i=0;i<points.length;i++){
            double[]val=new double[2];
            val[0]=points[i][0];
            val[1]=points[i][1];
            que.offer(val);
            if(que.size()>k){
                que.poll();
            }
        }
        int[][]res=new int[k][2];
        for(int i=0;i<k;i++){
            double[]val=que.poll();
            res[i][0]=(int)val[0];
            res[i][1]=(int)val[1];
        }
        return res;
        
    }
}
