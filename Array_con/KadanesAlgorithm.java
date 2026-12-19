package Array_con;

public class KadanesAlgorithm {

    public int maxSubArray(int[] nums) {
        int currsum = 0;
        int max = nums[0];
        // if negative sum is not allowed then we can use this approach
        // int max = 0;

        if(nums.length == 1) return nums[0];
        for (int i = 0; i < nums.length; i++ ){
            currsum  += nums[i];
            max = Math.max(currsum, max);
            if(currsum < 0){
                currsum = 0;
            } 
        }
        return max;
    }
}

