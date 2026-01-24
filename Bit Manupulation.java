Example 1:

Input: start = 10, goal = 7
Output: 3
Explanation: The binary representation of 10 and 7 are 1010 and 0111 respectively. We can convert 10 to 7 in 3 steps:
- Flip the first bit from the right: 1010 -> 1011.
- Flip the third bit from the right: 1011 -> 1111.
- Flip the fourth bit from the right: 1111 -> 0111.
It can be shown we cannot convert 10 to 7 in less than 3 steps. Hence, we return 3.
Example 2:

Input: start = 3, goal = 4
Output: 3
Explanation: The binary representation of 3 and 4 are 011 and 100 respectively. We can convert 3 to 4 in 3 steps:
- Flip the first bit from the right: 011 -> 010.
- Flip the second bit from the right: 010 -> 000.
- Flip the third bit from the right: 000 -> 100.
It can be shown we cannot convert 3 to 4 in less than 3 steps. Hence, we return 3.

class Solution {
    public int minBitFlips(int start, int goal) {
        int ans=start^goal;
        return countOnes(ans);
    }
    int countOnes(int n){
        int count=0;
        while(n>0){
            n&=(n-1);
            count++;
        }
        return count;
    }
}

Input: nums = [1,2,3]
Output: [[],[1],[2],[1,2],[3],[1,3],[2,3],[1,2,3]]

public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> res=new ArrayList<>();
        for(int i=0;i<1<<nums.length;i++){ //we Required 2^n results so we have to run
            List<Integer> row=new ArrayList<>();
            for(int j=0;j<nums.length;j++){
                if((i&1<<j)!=0) row.add(nums[j]);// to add to result or not based on 1 to n binary represention and 
            }
            res.add(row);
        }
        return res;
    }


find x-or range of number bt two numbers
class Solution {
    /* Function to find the XOR 
    of numbers from 1 to n */
    private int XORtillN(int n) {
        if(n % 4 == 1) return 1;
        if(n % 4 == 2) return n + 1;
        if(n % 4 == 3) return 0;
        return n;
    }
    
    /* Function to find the XOR 
    of numbers from L to R */
    public int findRangeXOR(int l, int r) {
        return XORtillN(l - 1) ^ XORtillN(r);
    }
    
Observe the pattern 👀

Let’s tabulate:

n	XOR(1..n)
1	1
2	3 (= n+1)
3	0
4	4 (= n)
5	1
6	7 (= n+1)
7	0
8	8 (= n)

👉 The result repeats every 4 numbers



// Online Java Compiler
// give unique Elements 
import java.util.*;
class Main {
    public static void main(String[] args) {
         int[] nums = {1, 2, 1, 3, 5, 2};
        System.out.println(Arrays.toString(getUnique(nums)));
    }
    static int[] getUnique(int []arr){
        int xor=0;
        for(int ele:arr){
            xor^=ele;
        }
        //finding diff bit 
        int bitDiff=(xor&(xor-1))^xor;
        int ans1=0;int ans2=0;
        for(int ele:arr){
            if((ele&bitDiff)==0){
                ans1^=ele;
            }
            else{
                ans2^=ele;
            }
        }
        if(ans1<ans2) return new int[]{ans1,ans2};
        else return  new int[]{ans2,ans1};
    }
}
